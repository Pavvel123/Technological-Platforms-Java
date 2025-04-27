package app.entity;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class EmployeeRepository {
    private final Map<Long, Employee> employees = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    // save employee
    public void save(Employee employee) {
        if (employee.getId() == null) {
            employee.setId(idGenerator.getAndIncrement());
        } else if (employees.containsKey(employee.getId())) {
            throw new IllegalArgumentException("Employee with ID " + employee.getId() + " already exists");
        }
        employees.put(employee.getId(), employee);
    }

    // find employee
    public Optional<Employee> findById(Long id) {
        return Optional.ofNullable(employees.get(id));
    }

    // delete employee
    public void delete(Long id) {
        if (!employees.containsKey(id)) {
            throw new IllegalArgumentException("Employee with ID " + id + " not found");
        }
        employees.remove(id);
    }

    public List<Employee> findAll() {
        return new ArrayList<>(employees.values());
    }
}