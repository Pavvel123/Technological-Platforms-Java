package app.entity;

import java.util.Optional;

public class EmployeeController {
    private final EmployeeRepository repository;

    public EmployeeController(EmployeeRepository repository) {
        this.repository = repository;
    }

    // add employee
    public String addEmployee(EmployeeDTO dto) {
        try {
            Employee employee = new Employee(
                dto.getId(),
                dto.getName(), 
                dto.getSurname(), 
                dto.getInternship(), 
                dto.getSalary(), 
                dto.getPosition()
            );
            repository.save(employee);
            return "done";
        } catch (IllegalArgumentException e) {
            return "bad request";
        }
    }

    public String getEmployee(Long id) {
        Optional<Employee> employee = repository.findById(id);
        return employee.map(e -> e.toString()) // lub formatowanie danych
                      .orElse("not found");
    }

    // delete employee
    public String deleteEmployee(Long id) {
        try {
            repository.delete(id);
            return "done";
        } catch (IllegalArgumentException e) {
            return "not found";
        }
    }
}