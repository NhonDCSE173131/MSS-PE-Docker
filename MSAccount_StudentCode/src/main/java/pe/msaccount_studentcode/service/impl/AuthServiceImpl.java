package pe.msaccount_studentcode.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.msaccount_studentcode.dto.AuthResponse;
import pe.msaccount_studentcode.dto.LoginRequest;
import pe.msaccount_studentcode.entity.StoreAccount;
import pe.msaccount_studentcode.exception.ApiException;
import pe.msaccount_studentcode.repo.SystemAccountRepository;
import pe.msaccount_studentcode.service.IAuthService;
import pe.msaccount_studentcode.util.JwtUtil;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class AuthServiceImpl implements IAuthService {

    private final SystemAccountRepository repo;
    private final JwtUtil jwt;

    @Override
    public AuthResponse login(LoginRequest req) {
        StoreAccount acc = repo.findByEmailAndPassword(req.email(), req.password())
                .orElseThrow(() -> new ApiException("AUTH_INVALID", "Invalid email or password", 401));

        if (Boolean.FALSE.equals(acc.getIsActive()))
            throw new ApiException("AUTH_INACTIVE", "Account is inactive", 403);

        String token = jwt.generate(acc.getEmail(), acc.getRole(), acc.getAccountId());
        return new AuthResponse(token);
    }
}