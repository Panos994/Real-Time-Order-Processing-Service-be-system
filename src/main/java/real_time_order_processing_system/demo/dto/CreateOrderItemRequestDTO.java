package real_time_order_processing_system.demo.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateOrderItemRequestDTO {

    private UUID productId;
    private int quantity;
}
