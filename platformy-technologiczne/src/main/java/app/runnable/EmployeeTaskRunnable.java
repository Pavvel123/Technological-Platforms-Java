package app.runnable;

import app.entity.Employee;
import app.generators.EmployeeGenerator;

import java.util.Set;

public class EmployeeTaskRunnable implements Runnable{
    private Set<Employee> employees;
    private int taskCount;

    public EmployeeTaskRunnable(Set<Employee> employees, int taskCount) {
        this.employees = employees;
        this.taskCount = taskCount;
    }

    @Override
    public  void run(){
        try{
            for (int i = 0; i < taskCount; i++) {
                Employee employee = EmployeeGenerator.generateEmployee();
                employees.add(employee);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
