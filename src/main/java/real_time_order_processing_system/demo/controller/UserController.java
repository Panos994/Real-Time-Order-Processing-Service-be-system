package real_time_order_processing_system.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import real_time_order_processing_system.demo.dto.CreateUserRequestDTO;
import real_time_order_processing_system.demo.dto.CreateUserResponseDTO;
import real_time_order_processing_system.demo.entity.Role;
import real_time_order_processing_system.demo.entity.User;
import real_time_order_processing_system.demo.service.UserService;

import java.util.UUID;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<CreateUserResponseDTO> createUser(@RequestBody CreateUserRequestDTO dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(dto));
    }
    @GetMapping
    public ResponseEntity<CreateUserResponseDTO> getUserByEmail(@RequestParam String email){
        User user = userService.findByEmail(email);
        return ResponseEntity.ok(CreateUserResponseDTO.builder()
                .userId(user.getId())
                .email(user.getEmail())
                .role(user.getRole())
                .build());
    }

    @PatchMapping("/{userId}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> assignRole(@PathVariable UUID userId, @RequestParam Role newRole){
        userService.assignRole(userId, newRole);
        return ResponseEntity.ok().build();
    }
}
