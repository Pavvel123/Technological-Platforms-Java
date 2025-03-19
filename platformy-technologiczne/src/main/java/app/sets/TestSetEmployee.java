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

    // Adding subordinates
    emp8.subordinates.add(emp1); // Sophia Wilson manages John Doe
    emp8.subordinates.add(emp9); // Sophia Wilson manages Daniel Moore
    emp1.subordinates.add(emp2); // John Doe manages Jane Smith
    emp1.subordinates.add(emp3); // John Doe manages Emily Davis
    emp1.subordinates.add(emp5); // John Doe manages David Brown
    emp2.subordinates.add(emp4); // Jane Smith manages Michael Johnson
    emp3.subordinates.add(emp6); // Emily Davis manages Sarah Williams
    emp3.subordinates.add(emp7); // Emily Davis manages James Miller
    emp6.subordinates.add(emp10); // Sarah Williams manages Olivia Taylor
    emp7.subordinates.add(emp10); // James Miller manages Olivia Taylor

    public HashSet<Employee> getEmployeesHashSet()
    {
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
    public TreeSet<Employee> getEmployeesTreeSet()
    {
        TreeSet<Employee> set = new TreeSet<Employee>();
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
