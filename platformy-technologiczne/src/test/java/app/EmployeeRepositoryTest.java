package app;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import app.entity.Employee;
import app.entity.EmployeeRepository;

public class EmployeeRepositoryTest {

    private EmployeeRepository employeeRepo;

    @BeforeEach
    private void setup() {
        employeeRepo = new EmployeeRepository();
        employeeRepo.save(new Employee(1L, "bruh", "moment", 0, 0, "skbidii"));
    }

    @Test
    public void attemptDeleteNonexistentObjectById() {
        assertThrows(IllegalArgumentException.class,
                () -> employeeRepo.delete(2L));
    }

    @Test
    public void attemptGetNonexistentObjectById() {
        Optional<Employee> employee = employeeRepo.findById(2L);
        assertThat(employee.isEmpty());
    }

    @Test
    public void attemptGetExistingObjectById() {
        Optional<Employee> employee = employeeRepo.findById(1L);
        assertThat(employee.isPresent());
    }

    @Test
    public void attemptSaveObjectWithPrimaryKeyAlreadyTaken() {
        Employee employeeToSave = new Employee(1L, "s", "b", 0, 0, "c");
        assertThrows(IllegalArgumentException.class, () -> employeeRepo.save(employeeToSave));
    }
}
