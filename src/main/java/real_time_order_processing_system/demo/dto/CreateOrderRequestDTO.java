package real_time_order_processing_system.demo.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateOrderRequestDTO {
    @NotEmpty
    private List<CreateOrderItemRequestDTO> items;

}
