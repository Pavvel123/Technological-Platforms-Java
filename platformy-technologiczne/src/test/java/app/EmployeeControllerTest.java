package app;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import app.entity.Employee;
import app.entity.EmployeeController;
import app.entity.EmployeeDTO;
import app.entity.EmployeeRepository;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class EmployeeControllerTest
{
    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeController employeeController;

    @BeforeEach
    public void setUp()
    {
        employeeRepository = new EmployeeRepository();
        employeeController = new EmployeeController(employeeRepository);
    }

    @Test
    public void addEmployee_whenNew_returnsDone()
    {
        EmployeeDTO dto = new EmployeeDTO(1L, "John", "Doe", 5, 50000, "Developer", null, null);
        String result = employeeController.addEmployee(dto);
        assertThat(result).isEqualTo("done");
    }

    @Test
    public void addEmployee_whenDuplicateId_returnsBadRequest()
    {
        EmployeeDTO dto = new EmployeeDTO(1L, "John", "Doe", 5, 50000, "Developer", null, null);
        employeeController.addEmployee(dto);
        String result = employeeController.addEmployee(dto); // adding twice with same ID
        assertThat(result).isEqualTo("bad request");
    }

    @Test
    public void getEmployee_whenExists_returnsToString()
    {
        EmployeeDTO dto = new EmployeeDTO(1L, "Jane", "Doe", 3, 60000, "Manager", null, null);
        Employee e = new Employee(dto.getId(), dto.getName(), dto.getSurname(), dto.getInternship(), dto.getSalary(), dto.getPosition());
        employeeController.addEmployee(dto);
        String result = employeeController.getEmployee(1L);
        assertThat(result.toString()).isEqualTo(e.toString());
    }

    @Test
    public void getEmployee_whenNotExists_returnsNotFound()
    {
        String result = employeeController.getEmployee(999L); // Assuming this ID does not exist
        assertThat(result).isEqualTo("not found");
    }

    @Test
    public void deleteEmployee_whenExists_returnsDone()
    {
        EmployeeDTO dto = new EmployeeDTO(1L, "Alice", "Smith", 2, 70000, "Designer", null, null);
        employeeController.addEmployee(dto);
        String result = employeeController.deleteEmployee(1L);
        assertThat(result).isEqualTo("done");
    }
    
    @Test
    public void deleteEmployee_whenNotExists_returnsNotFound()
    {
        String result = employeeController.deleteEmployee(999L); // Assuming this ID does not exist
        assertThat(result).isEqualTo("not found");
    }
}