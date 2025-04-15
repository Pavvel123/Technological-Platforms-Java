package app;

import app.entity.Department;
import app.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class TestDepartment {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("employeePU");
        EntityManager em = emf.createEntityManager();

        em.getTransaction().begin();

        // Tworzymy testowy departament
        Department department = new Department("HR");

        Employee employee1 = new Employee("Jan", "Kowalski", 5, 5000, "Manager");
        Employee employee2 = new Employee("Anna", "Nowak", 3, 4000, "Senior HR");
        Employee employee3 = new Employee("Piotr", "Zieliński", 1, 3000, "HR Assistant");


        department.addEmployee(employee1);
        department.addEmployee(employee2);
        department.addEmployee(employee3);

        em.persist(department);

        em.getTransaction().commit();

        em.close();
        emf.close();

        System.out.println("ITS WORK!");
    }
}
