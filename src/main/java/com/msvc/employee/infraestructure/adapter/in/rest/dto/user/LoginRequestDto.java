package com.msvc.employee.infraestructure.adapter.in.rest.dto.user;

public record LoginRequestDto(
        String email,
        String password) {
}
