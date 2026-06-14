package real_time_order_processing_system.demo.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import real_time_order_processing_system.demo.dto.CreateUserRequestDTO;
import real_time_order_processing_system.demo.dto.CreateUserResponseDTO;
import real_time_order_processing_system.demo.entity.Role;
import real_time_order_processing_system.demo.entity.User;
import real_time_order_processing_system.demo.repository.UserRepository;

import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public CreateUserResponseDTO createUser(CreateUserRequestDTO dto){
        User user = new User();
        if(userRepository.existsByEmail(dto.getEmail())){
            throw new IllegalArgumentException("Email already in use");
        }
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.ROLE_USER);

        userRepository.save(user);
        return CreateUserResponseDTO.builder()
                .userId(user.getId())
                .email(user.getEmail())
                .role(user.getRole())
                .build();
    }

    public User findByEmail(String email){
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
    @PreAuthorize("hasRole('ADMIN')")
    public void assignRole(UUID userId, Role newRole){
        User user = userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setRole(newRole);
    }
}
