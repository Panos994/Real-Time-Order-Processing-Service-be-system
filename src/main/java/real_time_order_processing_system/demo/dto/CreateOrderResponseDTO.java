package real_time_order_processing_system.demo.dto;

import lombok.*;
import real_time_order_processing_system.demo.entity.OrderStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateOrderResponseDTO {

    private BigDecimal totalAmount;
    private UUID orderId;
    private OrderStatus status;
    private List<CreateOrderItemResponseDTO> items;
}
