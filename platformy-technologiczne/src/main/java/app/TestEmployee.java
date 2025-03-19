package app;

import app.entity.Employee;
import app.utils.AlternativeEmployeeSort;

import java.util.*;

public class TestEmployee {

    private static void generateStatistics(Map<Employee, Integer> statistics, Set<Employee> subordinates)
    {
        for (Employee Employee : subordinates)
        {
            statistics.put(Employee, Employee.countAllSubElements());
        }
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Podaj sposób sortowania: brak, naturalny, alternatywny");
            return;
        }

        Set<Employee> subordinates;
        Map<Employee, Integer> statistics;

        switch (args[0].toLowerCase()) {
            case "brak":
                subordinates = new HashSet<>();
                statistics = new HashMap<>();
                break;
            case "naturalny":
                subordinates = new TreeSet<>();
                statistics = new TreeMap<>();
                break;
            case "alternatywny":
                subordinates = new TreeSet<>(new AlternativeEmployeeSort());
                statistics = new TreeMap<>(new AlternativeEmployeeSort());
                break;
            default:
                System.out.println("Nieznany tryb sortowania: " + args[0]);
                return;
        }

        Employee Employee1 = new Employee("Jakub", "Pastuszka", 10, 100, "Boss");
        Employee Employee2 = new Employee("Paweł", "Kurpiewski", 8, 200, "Cleaner");
        Employee Employee3 = new Employee("Mikołaj", "Kuźmicz", 100, 1000, "CEO");
        Employee Employee4 = new Employee("Filip", "Pudlak", 0, 1, "Lecturer");

        Employee1.addSubordinate(Employee2);
        Employee1.addSubordinate(Employee3);
        Employee1.addSubordinate(Employee4);
        Employee2.addSubordinate(Employee3);
        Employee2.addSubordinate(Employee4);
        Employee3.addSubordinate(Employee4);


        // Dodajemy testowych użytkowników
        subordinates.add(Employee1);
        subordinates.add(Employee2);
        subordinates.add(Employee3);
        subordinates.add(Employee4);


        // Wypisywanie drzewa użytkowników
        System.out.println("Drzewo uzytkownikow:");
        for (Employee Employee : subordinates){
            Employee.printEmployeeTree("", true);
        }

        // generating statistics: number of elements (subordinates) in all subsets
        generateStatistics(statistics, subordinates);
        System.out.println("\nStatistics:");
        for (Map.Entry<Employee, Integer> entry : statistics.entrySet())
        {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
    }
}
