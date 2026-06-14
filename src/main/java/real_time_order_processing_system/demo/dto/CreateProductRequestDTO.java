package real_time_order_processing_system.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateProductRequestDTO {
    @NotBlank
    private String name;
    @Positive
    private BigDecimal price;
    @PositiveOrZero
    private int stockQuantity;
}
