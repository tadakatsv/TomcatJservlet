package org.example.app.mapper;

import org.example.app.dto.employee.EmployeeDtoRequest;
import org.example.app.entity.Employee;

public class EmployeeMapper {

    public Employee toEntity(EmployeeDtoRequest request){
        Employee employee = new Employee();
        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setPosition(request.position());
        employee.setPhone(request.phone());
        return employee;
    }
}
