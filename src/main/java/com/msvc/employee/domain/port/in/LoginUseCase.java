package com.msvc.employee.domain.port.in;

import com.msvc.employee.domain.models.User;

public interface LoginUseCase {

    User login(String email, String password);

}
