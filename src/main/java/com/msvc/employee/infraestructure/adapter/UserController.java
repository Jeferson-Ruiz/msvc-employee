package com.msvc.employee.infraestructure.adapter;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.msvc.employee.domain.models.User;
import com.msvc.employee.domain.port.in.LoginUseCase;
import com.msvc.employee.infraestructure.adapter.in.rest.dto.user.LoginRequestDto;
import com.msvc.employee.infraestructure.adapter.in.rest.mapper.LoginMapperDto;

@RestController
public class UserController {

    private final LoginUseCase loginUseCase;

    public UserController(LoginUseCase loginUseCase) {
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/api/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDto request) {
        User user = loginUseCase.login(request.email(), request.password());
        return ResponseEntity.ok(LoginMapperDto.toDto(user));
    }
}
