package app;

import java.util.Scanner;

import app.database.Database;
import app.entity.Department;
import app.entity.Employee;

public class TestDatabase {
    public static void main(String[] args) {

        // Initialize Databse
        Database db = new Database("employeePU");
        Scanner input = new Scanner(System.in);

        // Initialize departments
        Department departmentHR = initializeDepartment(db, "HR");
        Department departmentIT = initializeDepartment(db, "IT");

        // inicjalize emplyess
        initializeEmployees(db, departmentHR, departmentIT);
        
        // main loop
        runMainLoop(db, departmentIT, input);
        
        // generate raports
        generateReports(db, departmentHR);
        
        cleanup(db, input);
    }

    private static Department initializeDepartment(Database db, String name) {
        Department department = new Department(name);
        db.addDepartment(department);
        return department;
    }

    private static void initializeEmployees(Database db, Department hr, Department it) {
        db.addEmployee(new Employee("Jan", "Kowalski", 5, 5000, "Manager"), hr.getId());
        db.addEmployee(new Employee("Anna", "Nowak", 3, 4000, "Senior HR"), hr.getId());
        db.addEmployee(new Employee("Piotr", "Zieliński", 1, 3000, "HR Assistant"), hr.getId());
        db.addEmployee(new Employee("Krzysztof", "Nowak", 2, 3500, "Junior HR"), hr.getId());
        db.addEmployee(new Employee("Michał", "Kowalski", 4, 4500, "Senior Developer"), it.getId());
        db.addEmployee(new Employee("Tomasz", "Zieliński", 1, 3000, "Junior Developer"), it.getId());
    }

    private static void runMainLoop(Database db, Department defaultDepartment, Scanner input) {
        boolean end = false;
        while(!end) {
            System.out.println("\nAvailable commands: Add employee, Print all employees, Print N employees, Delete employee by id, Quit");
            String command = input.nextLine();
            
            switch (command) {
                case "Add employee":
                    addNewEmployee(db, defaultDepartment, input);
                    break;
                case "Print all employees":
                    printAllEmployees(db);
                    break;
                case "Print N employees":
                    printNLimitedEmployees(db, input);
                    break;
                case "Delete employee by id":
                    deleteEmployeeById(db, input);
                    break;
                case "Quit":
                    end = true;
                    break;
                default:
                    System.out.println("Unknown command");
            }
        }
    }

    private static void addNewEmployee(Database db, Department department, Scanner input) {
        System.out.println("Set name: ");
        String name = input.nextLine();
        System.out.println("Set surname: ");
        String surname = input.nextLine();
        System.out.println("Set position: ");
        String position = input.nextLine();
        System.out.println("Set internship: ");
        int internship = input.nextInt();
        System.out.println("Set salary: ");
        int salary = input.nextInt();
        input.nextLine();
        
        db.addEmployee(new Employee(name, surname, internship, salary, position), department.getId());
        System.out.println("Employee added");
    }

    private static void printAllEmployees(Database db) {
        System.out.println("\nAll Departments:");
        db.getDepartments().forEach(d -> {
            System.out.println("Department: " + d.getName());
            d.getEmployees().forEach(e -> {
                System.out.println("- Employee: " + e.getName() + " " + e.getSurname() + 
                                  ", Position: " + e.getPosition() + ", ID: " + e.getId());
            });
        });
    }

    private static void printNLimitedEmployees(Database db, Scanner input) {
        System.out.print("Set N: ");
        int limit = input.nextInt();
        input.nextLine(); // consume newline
        db.getEmployees(limit).forEach(e -> {
            System.out.println("- Employee: " + e.getName() + " " + e.getSurname() + 
                              ", Position: " + e.getPosition());
        });
    }

    private static void deleteEmployeeById(Database db, Scanner input) {
        System.out.print("Select employee to delete by ID: ");
        Long id = input.nextLong();
        input.nextLine(); // consume newline
        db.removeEmployee(id);
        System.out.println("Employee removed");
    }

    private static void generateReports(Database db, Department hrDepartment) {
        System.out.println("\nEmployees below average pay:");
        db.getEmployeesBelowAveragePay().forEach(e -> {
            System.out.println("Employee: " + e.getName() + " " + e.getSurname() + 
                             ", Position: " + e.getPosition() + ", Salary: " + e.getSalary());
        });

        System.out.println("\nEmployees with highest pay:");
        db.getEmployeesWithHighestPay().forEach(e -> {
            System.out.println("Employee: " + e.getName() + " " + e.getSurname() + 
                             ", Position: " + e.getPosition() + ", Salary: " + e.getSalary() + 
                             ", Department: " + e.getDepartment().getName());
        });

        System.out.println("\nEmployees with internship higher than 2:");
        db.getEmployeesWithHigherInternshipThan(2).forEach(e -> {
            System.out.println("Employee: " + e.getName() + " " + e.getSurname() + 
                             ", Position: " + e.getPosition() + ", Internship: " + e.getInternship());
        });

        System.out.println("\n3 Employees with highest internships:");
        db.getManyEmployeesWithHighestIntership(3).forEach(e -> {
            System.out.println("Employee: " + e.getName() + " " + e.getSurname() + 
                             ", Position: " + e.getPosition() + ", Internship: " + e.getInternship());
        });

        System.out.println("\nEmployees from HR department:");
        db.getEmployeesByDepartmentId(hrDepartment.getId()).forEach(e -> {
            System.out.println("Employee: " + e.getName() + " " + e.getSurname() + 
                             ", Position: " + e.getPosition() + ", Department: " + e.getDepartment().getName());
        });

        System.out.println("\nFour employees but without HR department:");
        db.removeDepartment(hrDepartment.getId());
        db.getEmployees(4).forEach(e -> {
            System.out.print("# Employee: " + e.getName() + " " + e.getSurname() + 
                           ", Position: " + e.getPosition() + ", Department: ");
            try {
                System.out.println(e.getDepartment().getName());
            } catch (NullPointerException ex) {
                System.out.println("null");
            }
        });
    }


    private static void cleanup(Database db, Scanner input) {
        input.close();
        db.close();
    }
}
