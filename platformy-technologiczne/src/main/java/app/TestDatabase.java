package app;

import app.database.Database;
import app.entity.Department;
import app.entity.Employee;

public class TestDatabase {
    public static void main(String[] args) {

        Department departmentHR = new Department("HR");
        Department departmentIT = new Department("IT");
        Employee employee1 = new Employee("Jan", "Kowalski", 5, 5000, "Manager");
        Employee employee2 = new Employee("Anna", "Nowak", 3, 4000, "Senior HR");
        Employee employee3 = new Employee("Piotr", "Zieliński", 1, 3000, "HR Assistant");
        Employee employee4 = new Employee("Krzysztof", "Nowak", 2, 3500, "Junior HR");
        Employee employee5 = new Employee("Michał", "Kowalski", 4, 4500, "Senior Developer");
        Employee employee6 = new Employee("Tomasz", "Zieliński", 1, 3000, "Junior Developer");
        Employee employee7 = new Employee("Krzysztof", "Nowak", 2, 3500, "Junior HR");

        Database db = new Database("employeePU");
        db.addDepartment(departmentHR);
        db.addDepartment(departmentIT);
        db.addEmployee(employee1, departmentHR.getId());
        db.addEmployee(employee2, departmentHR.getId());
        db.addEmployee(employee3, departmentHR.getId());
        db.addEmployee(employee4, departmentHR.getId());
        db.addEmployee(employee5, departmentIT.getId());
        db.addEmployee(employee6, departmentIT.getId());
        db.addEmployee(employee7, departmentHR.getId());

        System.out.println("\nAll Departments:");
        db.getDepartments().forEach(d -> {
            System.out.println("Department: " + d.getName());
            d.getEmployees().forEach(e -> {
                System.out.println(
                        "- Employee: " + e.getName() + " " + e.getSurname() + ", Position: " + e.getPosition());
            });
        });

        System.out.println("\nEmployees below average pay:");
        db.getEmployeesBelowAveragePay().forEach(e -> {
            System.out.println("Employee: " + e.getName() + " " + e.getSurname() + ", Position: " + e.getPosition()
                    + ", Salary: " + e.getSalary());
            ;
        });

        System.out.println("\nEmployees with highest pay:");
        db.getEmployeesWithHighestPay().forEach(e -> {
            System.out.println("Employee: " + e.getName() + " " + e.getSurname() + ", Position: " + e.getPosition()
                    + ", Salary: " + e.getSalary());
            ;
        });

        System.out.println("\nEmployees with intership higher than 2:");
        db.getEmployeesWithHigherInternshipThan(2).forEach(e -> {
            System.out.println("Employee: " + e.getName() + " " + e.getSurname() + ", Position: " + e.getPosition()
                    + ", Internship: " + e.getInternship());
            ;
        });

        System.out.println("\n3 Employees with highest interships:");
        db.getManyEmployeesWithHighestIntership(3).forEach(e -> {
            System.out.println("Employee: " + e.getName() + " " + e.getSurname() + ", Position: " + e.getPosition()
                    + ", Internship: " + e.getInternship());
            ;
        });

        System.out.println("\nEmployees from HR department:");
        db.getEmployeesByDepartmentId(departmentHR.getId()).forEach(e -> {
            System.out.println("Employee: " + e.getName() + " " + e.getSurname() + ", Position: " + e.getPosition());
            ;
        });

        System.out.println("\nDepartments but without employee1 (Jan Kowalski):");
        db.removeEmployee(employee1.getId());
        db.getDepartments().forEach(d -> {
            System.out.println("Department: " + d.getName());
            d.getEmployees().forEach(e -> {
                System.out.println(
                        "+ Employee: " + e.getName() + " " + e.getSurname() + ", Position: " + e.getPosition());
            });
        });

        System.out.println("\nFour employees but without HR department:");
        db.removeDepartment(departmentHR.getId());
        db.getEmployees(4).forEach(e -> {
            System.out.print("# Employee: " + e.getName() + " " + e.getSurname() + ", Position: " + e.getPosition()
                    + ", Department: ");
            try {
                System.out.println(e.getDepartment().getName());
            } catch (NullPointerException ex) {
                System.out.println("null");
            }
        });

        db.close();
    }
}
