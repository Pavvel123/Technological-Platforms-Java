package app;

import org.jfree.chart.ChartFactory;

import app.entity.Company;
import app.entity.CompanyStatistics;
// copilot
import org.jfree.chart.JFreeChart;
import org.jfree.chart.ChartUtils;
import org.jfree.data.category.DefaultCategoryDataset;
import java.io.File;
import java.io.IOException;

public class TestCompany {
    public static void main(String[] args) {

        // Removed instantiation of ChartFactory as it is a utility class
        // Create a dataset for the bar chart
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        // copilot

        int[] threadCounts = {1, 2, 4, 8};
        for (int i : threadCounts) {
            Company company = new Company();
            company = new Company();
            long startTime = System.nanoTime();
            company.generateEmployees(10_000_000, i);
            long endTime = System.nanoTime();
            long duration = endTime - startTime; // Duration in nanoseconds
            System.out.println("Total employees: " + company.getEmployeeCount());
            dataset.addValue(duration / 1_000_000, "generating employees", i + " threads");

            
            CompanyStatistics companyStatistics = new CompanyStatistics(company);
            startTime = System.nanoTime();
            companyStatistics.generateStatistics(i);
            endTime = System.nanoTime();
            duration = endTime - startTime; // Duration in nanoseconds
            dataset.addValue(duration / 1_000_000, "generating statistics", i + " threads");
            System.out.println(companyStatistics.getMeanInternship());
            System.out.println(companyStatistics.getMeanWage());
            System.out.println(companyStatistics.getMedianInternship());
            System.out.println(companyStatistics.getMedianWage());
        }

        // Create the bar chart
        JFreeChart barChart = ChartFactory.createBarChart(
            "Sample Bar Chart", // Chart title
            "Category",         // X-axis label
            "Value",            // Y-axis label
            dataset             // Dataset
        );
        // Save the chart as an image file
        try {
            ChartUtils.saveChartAsPNG(new File("statistics_time.png"), barChart, 800, 600);
            System.out.println("Bar chart saved");
        } catch (IOException e) {
            System.err.println("Error saving the bar chart: " + e.getMessage());
        }

        // System.out.println("Time taken to generate employees: " + duration / 1_000_000_000.0 + " s");

        for (int i = 1; i < 11; i++) {
        }
        // System.out.println("Time taken to create CompanyStatistics: " + duration / 1_000_000_000.0 + " s");
        
    }
}
