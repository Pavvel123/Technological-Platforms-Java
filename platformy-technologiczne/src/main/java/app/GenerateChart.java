package app;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;

public class GenerateChart {
    public static void main(String[] args)
    {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        try
        {
            File file = new File("wyniki.txt");
            Scanner scanner = new Scanner(file);
            for (int i = 0; i < 8; i++)
            {
                int threads = scanner.nextInt();
                long timeGen = scanner.nextLong();
                long timeStat = scanner.nextLong();
                
                dataset.addValue(timeGen / 1_000_000, "generating employees", threads + " threads");
                dataset.addValue(timeStat / 1_000_000, "generating statistics", threads + " threads");
            }
            scanner.close();
            // Create the bar chart
            
            JFreeChart barChart = ChartFactory.createBarChart(
            "Multithreading analysis", // Chart title
            "Threads", // X-axis label
            "Time", // Y-axis label
            dataset // Dataset
            );
            // Save the chart as an image file
            try {
                ChartUtils.saveChartAsPNG(new File("statistics_time.png"), barChart, 800, 600);
            System.out.println("Bar chart saved");
            } catch (IOException e) {
                System.err.println("Error saving the bar chart: " + e.getMessage());
            }
            
        }
        catch (IOException e)
        {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
    
}
