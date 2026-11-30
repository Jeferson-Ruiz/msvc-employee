package com.msvc.employee.infraestructure.adapter.in.rest.mapper;

import com.msvc.employee.domain.models.User;
import com.msvc.employee.infraestructure.adapter.in.rest.dto.user.LoginResponseDto;

public class LoginMapperDto {

    public static LoginResponseDto toDto(User user) {
        return new LoginResponseDto(
                user.getId(),
                user.getEmail(),
                user.isSystemAccess());
    }
}
