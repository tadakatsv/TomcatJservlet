package org.example.app.dto.employee;

public record EmployeeDtoRequest(
        Long id,
        String firstName,
        String lastName,
        String position,
        String phone) {
}
