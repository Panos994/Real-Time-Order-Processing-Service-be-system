package real_time_order_processing_system.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import real_time_order_processing_system.demo.dto.CreateOrderRequestDTO;
import real_time_order_processing_system.demo.dto.CreateOrderResponseDTO;
import real_time_order_processing_system.demo.entity.Order;
import real_time_order_processing_system.demo.entity.OrderItem;
import real_time_order_processing_system.demo.entity.OrderStatus;
import real_time_order_processing_system.demo.security.CustomUserDetails;
import real_time_order_processing_system.demo.service.OrderService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<CreateOrderResponseDTO> createOrder(@RequestBody CreateOrderRequestDTO dto, @RequestHeader("Idempotency-Key") String idempotencyKey, @AuthenticationPrincipal CustomUserDetails user){
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(dto, user.getUser().getId(), idempotencyKey));
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN') or hasRole('EMPLOYEE')")
    public ResponseEntity<List<CreateOrderResponseDTO>> getOrdersUser(@PathVariable UUID userId){
        return ResponseEntity.status(HttpStatus.OK).body(mapToResponse(orderService.getOrderByUser(userId)));
    }

    @GetMapping("/status")
    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLOYEE')")
    public ResponseEntity<List<CreateOrderResponseDTO>> getOrdersStatus(@RequestParam OrderStatus status){
        return ResponseEntity.status(HttpStatus.OK).body(mapToResponse(orderService.getOrderByStatus(status)));
    }

    private CreateOrderResponseDTO mapToResponse(Order order){
        return CreateOrderResponseDTO.builder()
                .orderId(order.getId())
                .totalAmount(order.getTotalAmount())
                .status(order.getStatus())
                .build();
    }
    private List<CreateOrderResponseDTO> mapToResponse(List<Order> orders){
        return orders.stream().map(this::mapToResponse).toList();
    }

}
