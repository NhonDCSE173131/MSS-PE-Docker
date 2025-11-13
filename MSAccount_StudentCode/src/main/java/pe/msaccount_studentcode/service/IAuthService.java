package pe.msaccount_studentcode.service;


import pe.msaccount_studentcode.dto.AuthResponse;
import pe.msaccount_studentcode.dto.LoginRequest;

public interface IAuthService {
    AuthResponse login(LoginRequest req);
}
