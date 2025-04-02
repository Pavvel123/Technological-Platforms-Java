package app.entity;

import java.util.ArrayList;

import java.util.List;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReference;

import app.runnable.CompanyMeanRunnable;
import app.runnable.CompanyMedianRunnable;
import lombok.Getter;

@Getter
public class CompanyStatistics {
    private Company company;
    private AtomicReference<Double> meanWage = new AtomicReference<Double>(0.0);
    private AtomicReference<Double> medianWage = new AtomicReference<Double>(0.0);
    private AtomicReference<Double> meanInternship = new AtomicReference<Double>(0.0);
    private AtomicReference<Double> medianInternship = new AtomicReference<Double>(0.0);

    public CompanyStatistics(Company companyToAnalyze) {
        this.company = companyToAnalyze;
    }

    public void generateStatistics(int threadsNumber) {
        ConcurrentHashMap<Employee, String> employees = company.getEmployees();

        ExecutorService executor = Executors.newFixedThreadPool(threadsNumber);

        List<Number> interships = new ArrayList<>();
        employees.forEach((employee, string) -> {
            interships.add(employee.getInternship());
        });
        List<Number> wages = new ArrayList<>();
        employees.forEach((employee, string) -> {
            wages.add(employee.getSalary());
        });

        long startTime = System.nanoTime();
        executor.execute(new CompanyMeanRunnable(interships, meanInternship));
        executor.execute(new CompanyMeanRunnable(wages, meanWage));
        executor.execute(new CompanyMedianRunnable(interships, medianInternship));
        executor.execute(new CompanyMedianRunnable(wages, medianWage));

        executor.shutdown();

        // Wait to stop threads
        try {
            executor.awaitTermination(60_000_000L, java.util.concurrent.TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        long endTime = System.nanoTime();
        long duration = endTime - startTime; // Duration in nanoseconds
        // return duration / 1_000_000_000.0; // Duration in seconds
    }

}
