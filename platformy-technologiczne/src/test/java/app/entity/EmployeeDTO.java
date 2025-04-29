package app.entity;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDTO {
    private Long id;
    private String name;
    private String surname;
    private int internship;
    private double salary;
    private String position;
    private Long departmentId; 
    private Long supervisorId; 

    public EmployeeDTO(Long id, String name, String surname, int internship, double salary, String position, Long departmentId, Long supervisorId) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.internship = internship;
        this.salary = salary;
        this.position = position;
        this.departmentId = departmentId;
        this.supervisorId = supervisorId;
    }
}