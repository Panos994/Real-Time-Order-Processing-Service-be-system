package real_time_order_processing_system.demo.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiError {
    private String error;
    private String message;
    private int status;
    private LocalDateTime timestamp;
    private String path;
}
