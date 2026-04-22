package backend.taskmanagerbackend.service;


import backend.taskmanagerbackend.config.JwtUtil;
import backend.taskmanagerbackend.dto.AuthResponse;
import backend.taskmanagerbackend.dto.LoginRequest;
import backend.taskmanagerbackend.dto.RegisterRequest;
import backend.taskmanagerbackend.model.User;
import backend.taskmanagerbackend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists!");
        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null &&
                request.getRole().equals("ADMIN")
                ? User.Role.ADMIN : User.Role.USER);

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getEmail(),
                user.getRole().name());
        return new AuthResponse(token, user.getRole().name(), user.getName());
    }

    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found!"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid password!");
        }

        String token = jwtUtil.generateToken(user.getEmail(),
                user.getRole().name());
        return new AuthResponse(token, user.getRole().name(), user.getName());
    }
}
