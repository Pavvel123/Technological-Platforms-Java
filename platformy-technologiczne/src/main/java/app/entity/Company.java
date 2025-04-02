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
            // Wait a while for existing tasks to terminate
            if (!executor.awaitTermination(60000L, java.util.concurrent.TimeUnit.MILLISECONDS)) {
                executor.shutdownNow(); // Cancel currently executing tasks
                // Wait a while for tasks to respond to being cancelled
                if (!executor.awaitTermination(60000L, java.util.concurrent.TimeUnit.MILLISECONDS))
                    System.err.println("Pool did not terminate");
            }
        } catch (InterruptedException ie) {
            // (Re-)Cancel if current thread also interrupted
            executor.shutdownNow();
            // Preserve interrupt status
            Thread.currentThread().interrupt();
        }

    }

    public int getEmployeeCount() {
        return employees.size();
    }

}
