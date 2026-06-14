package real_time_order_processing_system.demo.dto;

import lombok.*;
import real_time_order_processing_system.demo.entity.Role;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateUserResponseDTO {
    private UUID userId;
    private String email;
    private Role role;
}
