package com.challenge.api.store;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class EmployeeStore {

    private final Map<UUID, Employee> employees = new ConcurrentHashMap<>();

    public EmployeeStore() {
        // some data for later
        initializeMockData();
    }

    public Employee save(Employee employee) {
        employees.put(employee.getUuid(), employee);
        return employee;
    }

    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }

    public Optional<Employee> findByUuid(UUID uuid) {
        return Optional.ofNullable(employees.get(uuid));
    }

    private void initializeMockData() {
        // Create mock employee 1
        EmployeeImp emp1 = new EmployeeImp();
        emp1.setUuid(UUID.fromString("550e8400-e29b-41d4-a716-446655440001"));
        emp1.setFirstName("John");
        emp1.setLastName("Doe");
        emp1.setFullName("John Doe");
        emp1.setSalary(75000);
        emp1.setAge(30);
        emp1.setJobTitle("Software Engineer");
        emp1.setEmail("john.doe@company.com");
        emp1.setContractHireDate(Instant.parse("2022-01-15T00:00:00Z"));
        employees.put(emp1.getUuid(), emp1);

        // Create mock employee 2
        EmployeeImp emp2 = new EmployeeImp();
        emp2.setUuid(UUID.fromString("550e8400-e29b-41d4-a716-446655440002"));
        emp2.setFirstName("Jane");
        emp2.setLastName("Smith");
        emp2.setFullName("Jane Smith");
        emp2.setSalary(85000);
        emp2.setAge(28);
        emp2.setJobTitle("Senior Software Engineer");
        emp2.setEmail("jane.smith@company.com");
        emp2.setContractHireDate(Instant.parse("2021-03-10T00:00:00Z"));
        employees.put(emp2.getUuid(), emp2);

        // Create mock employee 3
        EmployeeImp emp3 = new EmployeeImp();
        emp3.setUuid(UUID.fromString("550e8400-e29b-41d4-a716-446655440003"));
        emp3.setFirstName("Bob");
        emp3.setLastName("Johnson");
        emp3.setFullName("Bob Johnson");
        emp3.setSalary(95000);
        emp3.setAge(35);
        emp3.setJobTitle("Tech Lead");
        emp3.setEmail("bob.johnson@company.com");
        emp3.setContractHireDate(Instant.parse("2020-06-01T00:00:00Z"));
        employees.put(emp3.getUuid(), emp3);
    }
}
