package com.msvc.employee.infraestructure.adapter.in.rest.dto.user;

public record LoginResponseDto(
        Long employeeId,
        String email,
        boolean active) {
}
