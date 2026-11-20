package com.msvc.employee.domain.port.out;

import java.util.Optional;
import com.msvc.employee.domain.models.User;

public interface UserLoginRepositoryPort {

    Optional<User> findByEmail(String email);
}
