package app.runnable;

import app.entity.Employee;
import app.generators.EmployeeGenerator;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class EmployeeTaskRunnable implements Runnable {
    private ConcurrentHashMap<Employee, String> employees;
    private int taskCount;
    private int start;
    private Set<Employee> employeeBuffer;

    public EmployeeTaskRunnable(ConcurrentHashMap<Employee, String> employees, int taskCount, int start) {
        this.employees = employees;
        this.taskCount = taskCount;
        this.start = start;
        this.employeeBuffer = new HashSet<Employee>();
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < taskCount; i++) {
                employeeBuffer.add(EmployeeGenerator.generateEmployee());
            }
            employeeBuffer.forEach(employee -> {
                employees.putIfAbsent(employee, "Person " + start);
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
