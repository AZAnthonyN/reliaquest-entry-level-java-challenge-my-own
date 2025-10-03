package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImp;
import com.challenge.api.store.EmployeeStore;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeStore employeeStore;

    public EmployeeServiceImpl(EmployeeStore employeeStore) {
        this.employeeStore = employeeStore;
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeStore.findAll();
    }

    @Override
    public Employee getEmployeeByUuid(UUID uuid) {
        return employeeStore
                .findByUuid(uuid)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with UUID: " + uuid));
    }

    @Override
    public Employee createEmployee(CreateEmployeeRequest request) {
        EmployeeImp employee = new EmployeeImp();
        employee.setUuid(UUID.randomUUID());
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setFullName(request.getFirstName() + " " + request.getLastName());
        employee.setSalary(request.getSalary());
        employee.setAge(request.getAge());
        employee.setJobTitle(request.getJobTitle());
        employee.setEmail(request.getEmail());
        employee.setContractHireDate(request.getContractHireDate());
        return employeeStore.save(employee);
    }
}
