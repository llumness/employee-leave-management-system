package com.nicholas.leave.service;

import com.nicholas.leave.dto.CreateEmployeeRequest;
import com.nicholas.leave.entity.Employee;
import com.nicholas.leave.exception.ResourceNotFoundException;
import com.nicholas.leave.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public Employee createEmployee(CreateEmployeeRequest request) {
        employeeRepository.findByEmail(request.email()).ifPresent(employee -> {
            throw new IllegalArgumentException("Employee email already exists");
        });

        Employee employee = new Employee();
        employee.setFirstName(request.firstName());
        employee.setLastName(request.lastName());
        employee.setEmail(request.email());
        employee.setDepartment(request.department());
        employee.setJobTitle(request.jobTitle());
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployee(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));
    }
}
