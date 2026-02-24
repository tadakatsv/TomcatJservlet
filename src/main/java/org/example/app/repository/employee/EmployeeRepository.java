package org.example.app.repository.employee;

import org.example.app.entity.Employee;
import org.example.app.repository.BaseRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends BaseRepository<Employee> {
    // Створення нового запису
    Employee save(Employee employee);
    // Отримання всіх записів
    Optional<List<Employee>> getAll();

    // ---- Path Params ----------------------

    // Отримання запису за id
    Optional<Employee> getById(Long id);
    // Оновлення запису за id
    Employee update(Employee employee);
    // Видалення запису за id
    boolean deleteById(Long id);

}
