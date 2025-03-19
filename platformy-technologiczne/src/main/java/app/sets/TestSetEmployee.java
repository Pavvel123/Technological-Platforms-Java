package app.sets;

import java.util.*;
import app.entity.Employee;

public class TestSetEmployee
{
    Employee emp1 = new Employee("John", "Doe", 3, 50000.0, "Manager");
    Employee emp2 = new Employee("Jane", "Smith", 2, 45000.0, "Developer");
    Employee emp3 = new Employee("Emily", "Davis", 5, 60000.0, "Designer");
    Employee emp4 = new Employee("Michael", "Johnson", 1, 40000.0, "Intern");
    Employee emp5 = new Employee("David", "Brown", 4, 55000.0, "Tester");
    Employee emp6 = new Employee("Sarah", "Williams", 3, 48000.0, "Developer");
    Employee emp7 = new Employee("James", "Miller", 2, 43000.0, "Developer");
    Employee emp8 = new Employee("Sophia", "Wilson", 6, 62000.0, "Manager");
    Employee emp9 = new Employee("Daniel", "Moore", 7, 65000.0, "Designer");
    Employee emp10 = new Employee("Olivia", "Taylor", 3, 47000.0, "Developer");
    

    public HashSet<Employee> getEmployeesHashSet()
    {
        emp8.addSubordinate(emp1); 
        emp8.addSubordinate(emp9); 
        emp1.addSubordinate(emp2); 
        emp1.addSubordinate(emp3);
        emp1.addSubordinate(emp5); 
        emp2.addSubordinate(emp4);
        emp3.addSubordinate(emp6); 
        emp3.addSubordinate(emp7); 
        emp6.addSubordinate(emp10); 
        emp7.addSubordinate(emp10); 
        HashSet<Employee> set = new HashSet<Employee>();
        set.add(emp1);
        set.add(emp2);
        set.add(emp3);
        set.add(emp4);
        set.add(emp5);
        set.add(emp6);
        set.add(emp7);
        set.add(emp8);
        set.add(emp9);
        set.add(emp10);
        return set;
    }
    public TreeSet<Employee> getEmployeesTreeSet(Comparator<Employee> comparator)
    {
        emp8.addSubordinate(emp1); 
        emp8.addSubordinate(emp9); 
        emp1.addSubordinate(emp2); 
        emp1.addSubordinate(emp3);
        emp1.addSubordinate(emp5); 
        emp2.addSubordinate(emp4);
        emp3.addSubordinate(emp6); 
        emp3.addSubordinate(emp7); 
        emp6.addSubordinate(emp10); 
        emp7.addSubordinate(emp10); 
        TreeSet<Employee> set = new TreeSet<Employee>(comparator);
        set.add(emp1);
        set.add(emp2);
        set.add(emp3);
        set.add(emp4);
        set.add(emp5);
        set.add(emp6);
        set.add(emp7);
        set.add(emp8);
        set.add(emp9);
        set.add(emp10);
        return set;
    }
}
