package com.msvc.employee.infraestructure.adapter.out.user;

import java.util.Optional;
import org.springframework.stereotype.Component;
import com.msvc.employee.domain.models.User;
import com.msvc.employee.domain.port.out.UserLoginRepositoryPort;
import com.msvc.employee.domain.port.out.UserRepositoryPort;

@Component
public class UserLoginRepositoryAdapter implements UserLoginRepositoryPort {

    private final UserRepositoryPort userRepositoryPort;

    public UserLoginRepositoryAdapter(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return userRepositoryPort.findByEmail(email);
    }
}
