package real_time_order_processing_system.demo.dto;

import lombok.*;
import real_time_order_processing_system.demo.entity.Role;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponseDTO {

    private String token;
    private Role role;
}
