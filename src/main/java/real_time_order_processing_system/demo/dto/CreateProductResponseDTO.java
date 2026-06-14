package real_time_order_processing_system.demo.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateProductResponseDTO {
    private UUID productId;
    private String name;
    private BigDecimal price;
    private int stockQuantity;
}
