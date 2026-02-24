package org.example.app.service.employee;

import org.example.app.dto.employee.EmployeeDtoRequest;
import org.example.app.entity.Employee;
import org.example.app.mapper.EmployeeMapper;
import org.example.app.repository.employee.EmployeeRepository;
import org.example.app.repository.employee.EmployeeRepositoryImpl;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class EmployeeServiceImpl implements EmployeeService{
    private final EmployeeRepository repository = new EmployeeRepositoryImpl();
    private final EmployeeMapper mapper = new EmployeeMapper();

    @Override
    public Employee create(EmployeeDtoRequest request){
        Objects.requireNonNull(request,
                "Parameter in request must not be null.");
        Employee employee = mapper.toEntity(request);
        return repository.save(employee);
    }

    @Override
    public List<Employee> getAll(){
        return repository.getAll().orElse(Collections.emptyList());
    }

    @Override
    public Employee getById(Long id){
        Objects.requireNonNull(id,
                "Parameter in request must not be null.");
        return repository.getById(id).orElse(null);
    }

    @Override
    public Employee update(Long id, EmployeeDtoRequest request){
        Objects.requireNonNull(request ,"Parameter in request must not be null.");
        Objects.requireNonNull(id,"Parameter in request must not be null.");
        if(repository.getById(id).isPresent()){
            Employee employee = mapper.toEntity(request);
            employee.setId(id);
            return repository.update(employee);
        }
        return null;
    }

    @Override
    public boolean deleteById(Long id) {
        Objects.requireNonNull(id, "Parameter [id] must not be null!");
        // Просто викликаємо репозиторій. Він сам знає, чи є такий запис.
        return repository.deleteById(id);
    }
}
