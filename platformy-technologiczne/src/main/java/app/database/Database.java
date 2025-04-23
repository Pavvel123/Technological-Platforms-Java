package app.database;

import java.util.List;
import app.entity.Department;
import app.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Database {
    private EntityManagerFactory emf;
    private EntityManager entityManager;

    public Database(String persistenceUnitName) {
        this.emf = Persistence.createEntityManagerFactory(persistenceUnitName);
        this.entityManager = emf.createEntityManager();
    }

    public void close() {
        if (this.entityManager != null && this.entityManager.isOpen()) {
            this.entityManager.close();
        }
        if (this.emf != null && this.emf.isOpen()) {
            this.emf.close();
        }
    }

    // Adding
    public void addDepartment(Department department) {
        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        this.entityManager.persist(department);
        transaction.commit();
    }

    public void addEmployee(Employee employee, Long departmentId) {
        Department department = this.entityManager.find(Department.class, departmentId);
        if (department != null) {
            employee.setDepartment(department);
            department.addEmployee(employee);
        }
        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        this.entityManager.persist(employee);
        transaction.commit();
    }

    // Getting
    public List<Department> getDepartments() {
        return this.entityManager
                .createQuery("SELECT d FROM Department d", Department.class)
                .getResultList();
    }

    public List<Department> getDepartments(int limit) {
        return this.entityManager
                .createQuery("SELECT d FROM Department d", Department.class)
                .setMaxResults(limit)
                .getResultList();
    }

    public List<Employee> getEmployees() {
        return this.entityManager
                .createQuery("SELECT e FROM Employee e", Employee.class)
                .getResultList();
    }

    public List<Employee> getEmployees(int limit) {
        return this.entityManager
                .createQuery("SELECT e FROM Employee e", Employee.class)
                .setMaxResults(limit)
                .getResultList();
    }

    public List<Employee> getEmployeesByDepartmentId(Long departmentId) {
        return this.entityManager
                .createQuery("SELECT e FROM Employee e WHERE e.department.id = :departmentId", Employee.class)
                .setParameter("departmentId", departmentId)
                .getResultList();
    }

    public List<Employee> getManyEmployeesWithHighestIntership(int limit) {
        return this.entityManager.createQuery("SELECT e FROM Employee e ORDER BY e.internship DESC", Employee.class)
                .setMaxResults(limit).getResultList();
    }

    public List<Employee> getEmployeesWithHigherInternshipThan(int internship) {
        return this.entityManager
                .createQuery("SELECT e FROM Employee e WHERE e.internship > :internship", Employee.class)
                .setParameter("internship", internship)
                .getResultList();
    }

    public List<Employee> getEmployeesWithHighestPay() {
        return this.entityManager.createQuery(
                "SELECT emp FROM Employee emp WHERE emp.salary = (SELECT MAX(e.salary) FROM Employee e WHERE emp.department = e.department)",
                Employee.class)
                .getResultList();
    }

    public List<Employee> getEmployeesBelowAveragePay() {
        return this.entityManager.createQuery(
                "SELECT e FROM Employee e WHERE e.salary <= (SELECT AVG(e2.salary) FROM Employee e2)",
                Employee.class)
                .getResultList();
    }

    // Removing
    public void removeDepartment(Long departmentId) {
        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        List<Employee> employees = this.getEmployeesByDepartmentId(departmentId);
        for (Employee employee : employees) {
            employee.setDepartment(null);
        }
        Department department = this.entityManager.find(Department.class, departmentId);
        if (department != null) {
            this.entityManager.remove(department);
        }
        transaction.commit();
    }

    public void removeEmployee(Long employeeId) {
        EntityTransaction transaction = this.entityManager.getTransaction();
        transaction.begin();
        Department department = this.entityManager.find(Department.class, employeeId);
        if (department != null) {
            department.removeEmployee(employeeId);
        }
        Employee employee = this.entityManager.find(Employee.class, employeeId);
        if (employee != null) {
            this.entityManager.remove(employee);
        }
        transaction.commit();
    }
}
