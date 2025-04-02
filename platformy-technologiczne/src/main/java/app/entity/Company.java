package app.entity;

import app.runnable.EmployeeTaskRunnable;
import lombok.Getter;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Getter
public class Company {
    private ConcurrentHashMap<Employee, String> employees = new ConcurrentHashMap<>();

    public void generateEmployees(int count, int threadsNumber) {
        // Create threads
        ExecutorService executor = Executors.newFixedThreadPool(threadsNumber);

        // Thread pool calculation
        int baseCount = count / threadsNumber;
        int reamingCount = count % threadsNumber;
        int start;

        // Assigning task pool to threads
        long startTime = System.nanoTime();
        for (int i = 0; i < threadsNumber; i++) {
            int taskCount = baseCount;
            start = baseCount * i;
            if (i == threadsNumber - 1) {
                taskCount += reamingCount;
            }
            executor.execute(new EmployeeTaskRunnable(employees, taskCount, start));
        }
        executor.shutdown();

        // Wait to stop threads
        try {
            executor.awaitTermination(60_000_000L, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        long endTime = System.nanoTime();
        long duration = endTime - startTime; // Duration in nanoseconds
        // return duration / 1_000_000_000.0; // Duration in nanoseconds
    }

    public int getEmployeeCount() {
        return employees.size();
    }

}
