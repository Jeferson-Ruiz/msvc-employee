package com.msvc.employee.aplication.service;

import org.springframework.stereotype.Service;
import com.msvc.employee.domain.exception.InvalidCredentialsExeption;
import com.msvc.employee.domain.models.User;
import com.msvc.employee.domain.port.in.LoginUseCase;
import com.msvc.employee.domain.port.out.PasswordEncoderPort;
import com.msvc.employee.domain.port.out.UserLoginRepositoryPort;

@Service
public class LoginService implements LoginUseCase {

    private final UserLoginRepositoryPort userLoginRepositoryPort;
    private final PasswordEncoderPort passwordEncoderPort;

    public LoginService(UserLoginRepositoryPort userLoginRepositoryPort, PasswordEncoderPort passwordEncoderPort) {
        this.userLoginRepositoryPort = userLoginRepositoryPort;
        this.passwordEncoderPort = passwordEncoderPort;
    }

    @Override
    public User login(String email, String password) {
        User user = userLoginRepositoryPort.findByEmail(email).orElseThrow(() -> new InvalidCredentialsExeption());
        if (!user.isActive() || !passwordEncoderPort.matches(password, user.getPassword())) {
            throw new InvalidCredentialsExeption();
        }
        return user;
    }
}
