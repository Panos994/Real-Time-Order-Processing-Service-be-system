package real_time_order_processing_system.demo.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateOrderItemResponseDTO {

    private UUID orderItemId;
    private UUID orderId;
    private UUID productId;
    private BigDecimal priceAtPurchase;


}
