package com.osen.favorites_spotify.auth.infrastructure.controllers;

import com.osen.favorites_spotify.auth.application.dtos.AuthResponse;
import com.osen.favorites_spotify.auth.application.dtos.LoginRequest;
import com.osen.favorites_spotify.auth.application.dtos.RegisterRequest;
import com.osen.favorites_spotify.auth.application.dtos.UserResponse;
import com.osen.favorites_spotify.auth.application.mappers.AuthMapper;
import com.osen.favorites_spotify.auth.domain.exceptions.EntityNotFoundException;
import com.osen.favorites_spotify.auth.domain.models.User;
import com.osen.favorites_spotify.auth.domain.services.AuthService;
import com.osen.favorites_spotify.auth.domain.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;


@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<Void> createUser(@RequestBody @Valid RegisterRequest createUserDto) {
        authService.createUser(createUserDto);
        return ResponseEntity.accepted().build();
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody @Valid LoginRequest loginRequestDTO) {

            final User user = userService.findByEmail(loginRequestDTO.email())
                    .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));

            UserResponse userResponse = AuthMapper.toDto(user);

        if (!passwordEncoder.matches(loginRequestDTO.password(), user.getPassword())) {
            throw new BadCredentialsException("Credenciales inválidas");
        }
            final Map<String, String> tokens = authService.login(loginRequestDTO);
            log.info("Tokens generados correctamente");

            AuthResponse authResponse = new AuthResponse(userResponse, tokens.get("access-token"));

            return ResponseEntity.ok(authResponse);


    }

    @PostMapping("/refresh")
    public ResponseEntity<Map<String, String>> refresh(@RequestBody Map<String, String> request){
        String refreshToken = request.get("refresh");
        Map<String, String> newAccessToken = authService.refreshToken(refreshToken);
        return ResponseEntity.ok(newAccessToken);

    }

    @GetMapping("/me")
    public ResponseEntity<UserResponse> me(@AuthenticationPrincipal User user) {
        User me = userService.findByEmail(user.getEmail()).orElseThrow(() -> new EntityNotFoundException("User not found with email " + user.getEmail()));
        log.info("Usuario encontrado con nombre: " + me.getUsername());
        UserResponse userResponse = AuthMapper.toDto(me);
        return ResponseEntity.ok(userResponse);
    }


    @GetMapping("/check-status")
    public ResponseEntity<AuthResponse> checkStatus(
            @AuthenticationPrincipal User user,
            HttpServletRequest request) {

        // cuando la primera vez se chequea la existencia de un token
        if (user == null || user.getEmail() == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        User myUser = userService.findByEmail(user.getEmail())
                .orElseThrow(() -> new EntityNotFoundException("Uscoiner not found with email " + user.getEmail()));
        log.info("User encontrado: {}", user.getUsername());

        UserResponse userResponse = AuthMapper.toDto(myUser);

        String token = request.getHeader("Authorization")
                .substring(7);
        log.info("token encontrado {}", token);
        AuthResponse authResponse = new AuthResponse(
                userResponse,
                token);
        return ResponseEntity.ok(authResponse);
    }
}


