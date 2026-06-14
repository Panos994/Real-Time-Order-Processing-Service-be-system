package real_time_order_processing_system.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import real_time_order_processing_system.demo.dto.LoginRequestDTO;
import real_time_order_processing_system.demo.dto.LoginResponseDTO;
import real_time_order_processing_system.demo.repository.UserRepository;
import real_time_order_processing_system.demo.security.CustomUserDetails;
import real_time_order_processing_system.demo.service.CustomUserDetailsService;
import real_time_order_processing_system.demo.service.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO dto){
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(),dto.getPassword()));
        CustomUserDetails customUserDetails = (CustomUserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(customUserDetails.getUser().getId(), customUserDetails.getUsername());
        return ResponseEntity.ok(LoginResponseDTO.builder().token(token).role(customUserDetails.getUser().getRole()).build());
    }
}
