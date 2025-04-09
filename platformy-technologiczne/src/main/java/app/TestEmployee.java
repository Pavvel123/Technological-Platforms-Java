package app;

import app.entity.Employee;
import app.sets.TestSetEmployee;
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
        Scanner scn = new Scanner(System.in);
        String str1 = scn.next();
        scn.close();

        Set<Employee> subordinates;
        Map<Employee, Integer> statistics;
        TestSetEmployee testSet = new TestSetEmployee();


        switch (str1) {
            case "brak":
                subordinates = testSet.getEmployeesHashSet();
                statistics = new HashMap<>();
                break;
            case "naturalny":
                subordinates = testSet.getEmployeesTreeSet(null);
                statistics = new TreeMap<>();
                break;
            case "alternatywny":
                subordinates = testSet.getEmployeesTreeSet(new AlternativeEmployeeSort());
                statistics = new TreeMap<>(new AlternativeEmployeeSort());
                break;
            default:
                System.out.println("Nieznany tryb sortowania: " + args[0]);
                return;
        }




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
