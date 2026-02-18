package com.example.quickstartt.auth;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController{
    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest registerRequest){
        return authService.register(registerRequest.email(),registerRequest.password());
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest loginRequest){
        return authService.login(loginRequest.email(),loginRequest.password());
    }

    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody RefreshRequest refreshRequest){
        return authService.refresh(refreshRequest.refreshToken());
    }

    @PostMapping("/me")
    public String me(org.springframework.security.core.Authentication auth){
        return auth == null ? "NO_AUTH": auth.getName();
    }

}
