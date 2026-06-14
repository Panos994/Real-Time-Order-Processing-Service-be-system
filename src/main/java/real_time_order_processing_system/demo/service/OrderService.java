package real_time_order_processing_system.demo.service;

import jakarta.transaction.Transactional;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;
import real_time_order_processing_system.demo.dto.*;
import real_time_order_processing_system.demo.entity.*;
import real_time_order_processing_system.demo.exception.BadRequestException;
import real_time_order_processing_system.demo.exception.ConcurrencyException;
import real_time_order_processing_system.demo.exception.NotFoundException;
import real_time_order_processing_system.demo.repository.IdempotencyKeyRepository;
import real_time_order_processing_system.demo.repository.OrderRepository;
import real_time_order_processing_system.demo.repository.ProductRepository;
import real_time_order_processing_system.demo.repository.UserRepository;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.function.Supplier;
import java.util.stream.Collectors;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final IdempotencyKeyRepository idempotencyKeyRepository;

    private static final int MAX_RETRIES = 3;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository, ProductRepository productRepository, IdempotencyKeyRepository idempotencyKeyRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.idempotencyKeyRepository = idempotencyKeyRepository;
    }



    public CreateOrderResponseDTO createOrder(CreateOrderRequestDTO dto, UUID userId, String idempotencyKey) {
        return executeWithRetry(() -> doCreateOrder(dto, userId, idempotencyKey));
    }


    public <T> T executeWithRetry(Supplier<T> action) {
        int attemps = 0;
        while(true) {
            try {
                return action.get();
            } catch (ObjectOptimisticLockingFailureException ex){
                attemps++;
                if(attemps >= MAX_RETRIES){
                    throw new IllegalArgumentException("Failed to process order after %d attempts due to concurrent updates. Please try again later.".formatted(MAX_RETRIES));
                }
            }
        }
    }


    @Transactional
    public CreateOrderResponseDTO doCreateOrder(CreateOrderRequestDTO dto, UUID userId, String idempotencyKey) {

        String requestHash = buildRequestHash(dto);

        Optional<IdempotencyKey> existingOpt = idempotencyKeyRepository.findByIdempotencyKey(idempotencyKey);

        if (existingOpt.isPresent()) {
            IdempotencyKey existing = existingOpt.get();

            if (!existing.getRequestHash().equals(requestHash)) {
                throw new BadRequestException("Idempotency key already used with different request");
            }

            if (existing.getStatus() == IdempotencyStatus.COMPLETED) {
                Order existingOrder = orderRepository.findById(existing.getOrderId())
                        .orElseThrow(() -> new NotFoundException("Existing order not found"));

                return CreateOrderResponseDTO.builder()
                        .orderId(existingOrder.getId())
                        .status(existingOrder.getStatus())
                        .totalAmount(existingOrder.getTotalAmount())
                        .build();
            }

            if (existing.getStatus() == IdempotencyStatus.PROCESSING) {
                throw new ConcurrencyException("Order is already being processed");
            }
        }

        IdempotencyKey record = new IdempotencyKey();
        record.setIdempotencyKey(idempotencyKey);
        record.setUserId(userId);
        record.setRequestHash(requestHash);
        record.setStatus(IdempotencyStatus.PROCESSING);

        idempotencyKeyRepository.save(record);

        try {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new NotFoundException("User not found"));

            Order order = new Order();
            order.setUser(user);
            order.setStatus(OrderStatus.PENDING);

            List<OrderItem> items = new ArrayList<>();
            BigDecimal total = BigDecimal.ZERO;

            for (CreateOrderItemRequestDTO itemDto : dto.getItems()) {
                Product product = productRepository.findByIdWithLock(itemDto.getProductId())
                        .orElseThrow(() -> new NotFoundException("Product not found"));

                if (itemDto.getQuantity() <= 0) {
                    throw new BadRequestException("Quantity must be positive");
                }

                if (product.getStockQuantity() < itemDto.getQuantity()) {
                    throw new BadRequestException("Insufficient stock for product: " + product.getName());
                }

                product.setStockQuantity(product.getStockQuantity() - itemDto.getQuantity());

                OrderItem item = new OrderItem();
                item.setOrder(order);
                item.setProduct(product);
                item.setQuantity(itemDto.getQuantity());
                item.setPriceAtPurchase(product.getPrice());

                items.add(item);

                total = total.add(product.getPrice().multiply(BigDecimal.valueOf(itemDto.getQuantity())));
            }

            order.setOrderItems(items);
            order.setTotalAmount(total);
            order.setStatus(OrderStatus.CONFIRMED);

            orderRepository.save(order);

            record.setOrderId(order.getId());
            record.setStatus(IdempotencyStatus.COMPLETED);

            return CreateOrderResponseDTO.builder()
                    .orderId(order.getId())
                    .status(order.getStatus())
                    .totalAmount(order.getTotalAmount())
                    .build();

        } catch (Exception ex) {
            record.setStatus(IdempotencyStatus.FAILED);
            throw ex;
        }
    }


    private String buildRequestHash(CreateOrderRequestDTO dto) {
        String raw = dto.getItems().stream()
                .sorted(Comparator.comparing(CreateOrderItemRequestDTO::getProductId))
                .map(i -> i.getProductId() + ":" + i.getQuantity())
                .collect(Collectors.joining("|"));

        return DigestUtils.md5DigestAsHex(raw.getBytes(StandardCharsets.UTF_8));
    }

    public List<Order> getOrderByUser(UUID userId){
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User is not found with this id : " + userId));
        return orderRepository.findByUser_Id(user.getId());
    }

    public List<Order> getOrderByStatus(OrderStatus status){
        return orderRepository.findByStatus(status);
    }
}
