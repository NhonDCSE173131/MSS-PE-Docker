package pe.msaccount_studentcode.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.msaccount_studentcode.dto.AuthResponse;
import pe.msaccount_studentcode.dto.LoginRequest;
import pe.msaccount_studentcode.service.IAuthService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AuthController {

    private final IAuthService authService;

    /** Public: login -> JWT */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

    /** Healthcheck */
    @GetMapping("/health")
    public String health() { return "OK"; }
}