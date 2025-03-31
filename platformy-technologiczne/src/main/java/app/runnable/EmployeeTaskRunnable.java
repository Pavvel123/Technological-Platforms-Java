package app.runnable;

import app.entity.Employee;
import app.generators.EmployeeGenerator;

import java.util.concurrent.ConcurrentHashMap;

public class EmployeeTaskRunnable implements Runnable{
    private ConcurrentHashMap<Employee, String> employees;
    private int taskCount;
    private int start;

    public EmployeeTaskRunnable(ConcurrentHashMap<Employee, String> employees, int taskCount, int start) {
        this.employees = employees;
        this.taskCount = taskCount;
        this.start = start;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < taskCount; i++) {
                Employee employee = EmployeeGenerator.generateEmployee();
                employees.putIfAbsent(employee, "Person "+start);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
