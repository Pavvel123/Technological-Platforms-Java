package app.generators;

import app.entity.Employee;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class EmployeeGenerator {
    private static List<String> names = Arrays.asList("Jakub", "Michal", "Pawel", "Mikolaj", "Dawid");
    private static List<String>  surnames = Arrays.asList("Pastuszka", "Kuzmicz", "Kurpiewski", "Kowalski", "Niewczas");
    private static List<String> positions = Arrays.asList("Manager", "Developer", "Analyst", "HR", "Designer");
    private static Random random = new Random();

    // Generating employees
    public static Employee generateEmployee(){
        return new Employee(
            names.get(random.nextInt(names.size())),
                surnames.get(random.nextInt(surnames.size())),
                random.nextInt(30),                             // Internship 0-29
                3000 + (random.nextDouble()*7000),                     // Salary 3000-10000
                positions.get(random.nextInt(positions.size()))
        );
    }
}
