package app.database;

import java.util.HashSet;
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
        EntityTransaction transaction = this.entityManager.getTransaction();
        try {
            transaction.begin();    
            
            Department department = this.entityManager.find(Department.class, departmentId);

            // Departmet not exist
            if (department == null) {
                throw new IllegalArgumentException("Department with id " + departmentId + " not found");
            }

            employee.setDepartment(department);
            department.getEmployees().add(employee);
            
            this.entityManager.persist(employee);
            this.entityManager.merge(department);
            
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        }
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
        try {
            transaction.begin();

            Department department = this.entityManager.find(Department.class, departmentId);
            if (department == null) {
                throw new IllegalArgumentException("Department with id " + departmentId + " not found");
            }

            // Deleting all eployee
            for (Employee employee : department.getEmployees()) {
                employee.setDepartment(null);
                this.entityManager.merge(employee);
            }
            department.getEmployees().clear();

            this.entityManager.remove(department);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        }
    }

    public void removeEmployee(Long employeeId) {
        EntityTransaction transaction = this.entityManager.getTransaction();
        try {
            transaction.begin();

            Employee employee = this.entityManager.find(Employee.class, employeeId);
            if (employee == null) {
                throw new IllegalArgumentException("Employee with id " + employeeId + " not found");
            }

            // Usuń z departamentu
            Department department = employee.getDepartment();
            if (department != null) {
                department.getEmployees().remove(employee);
                this.entityManager.merge(department);
            }

            // Usuń z listy podwładnych przełożonego
            Employee supervisor = employee.getSupervisor();
            if (supervisor != null) {
                supervisor.getSubordinates().remove(employee);
                this.entityManager.merge(supervisor);
            }

            // Usuń powiązania z podwładnymi
            for (Employee subordinate : new HashSet<>(employee.getSubordinates())) {
                subordinate.setSupervisor(null);
                this.entityManager.merge(subordinate);
            }

            this.entityManager.remove(employee);
            transaction.commit();
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw new RuntimeException("Failed to remove employee", e);
        }
    }
}
