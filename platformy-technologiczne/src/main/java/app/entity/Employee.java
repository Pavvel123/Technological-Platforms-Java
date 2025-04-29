package app.entity;

import java.util.*;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Employee implements Comparable<Employee> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String surname;
    private int internship;
    private double salary;
    private String position;

    @OneToMany(mappedBy = "supervisor")
    private Set<Employee> subordinates;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne
    @JoinColumn(name = "supervisor_id")
    private Employee supervisor;

    public Employee(String name, String surname, int internship, double salary, String position) {
        this.name = name;
        this.surname = surname;
        this.internship = internship;
        this.salary = salary;
        this.position = position;
        this.subordinates = new HashSet<Employee>();
    }

    public Employee(Long id, String name, String surname, int internship, double salary, String position) {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.internship = internship;
        this.salary = salary;
        this.position = position;
        this.subordinates = new HashSet<Employee>();
    }

    public void addSubordinate(Employee subordinateToAdd) {
        if (!subordinates.contains(subordinateToAdd) && subordinateToAdd != null && !subordinateToAdd.equals(this)) {
            subordinates.add(subordinateToAdd);
            subordinateToAdd.setSupervisor(this);
        }
    }

    public void removeSubordinate(Employee subordinateToRemove) {
        if (subordinates.contains(subordinateToRemove)) {
            subordinates.remove(subordinateToRemove);
            subordinateToRemove.setSupervisor(null);
        }
    }

    @Override
    public String toString() {
        return "Employee{" +
                "position=" + position +
                ", surname='" + surname +
                ", name='" + name +
                ", internship='" + internship +
                ", salary='" + salary + '}';
    }

    public void printEmployeeTree(String prefix, boolean isTail) {
        System.out.println(prefix + (isTail ? "└── " : "├── ") + this);

        int count = 0;
        for (Employee subordinate : subordinates) {
            boolean isLast = (count == subordinates.size() - 1);
            subordinate.printEmployeeTree(prefix + (isTail ? "    " : "│   "), isLast);
            count++;
        }
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || !(object instanceof Employee)) {
            return false;
        }
        Employee other = (Employee) object;
        return this.internship == other.internship && this.surname.equals(other.surname) && this.name.equals(other.name)
                && this.salary == other.salary && this.position.equals(other.position);
    }

    @Override
    public int hashCode() {
        int hash = ((int)salary) * (name.hashCode()) * (surname.hashCode()) * (position.hashCode()) + internship;
        return hash;
    }

    @Override
    public int compareTo(Employee other) {
        if (this.surname.compareTo(other.surname) != 0) {
            return this.surname.compareTo(other.surname);
        }
        if (this.name.compareTo(other.name) != 0) {
            return this.name.compareTo(other.name);
        }
        if (this.position.compareTo(other.position) != 0) {
            return this.position.compareTo(other.position);
        }
        if (this.internship - other.internship != 0)
            return this.internship - other.internship;
        if (this.salary - other.salary > 0)
            return 1;
        if (this.salary - other.salary < 0)
            return -1;
        return 0;
    }

    public int countAllSubElements()
    {
        int count = subordinates.size();
        for (Employee subordinate : subordinates)
        {
            count += subordinate.countAllSubElements();
        }
        return count;
    }
}
