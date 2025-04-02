package app;

import app.entity.Company;
import app.entity.CompanyStatistics;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class TestCompany {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int threadCounts = input.nextInt();
        input.close();

        Company company = new Company();
        long startTime = System.nanoTime();
        company.generateEmployees(30_000_000, threadCounts);
        long endTime = System.nanoTime();
        long durationGen = endTime - startTime; // Duration in nanoseconds
        System.out.println("Total employees: " + company.getEmployeeCount());

        CompanyStatistics companyStatistics = new CompanyStatistics(company);
        startTime = System.nanoTime();
        companyStatistics.generateStatistics(threadCounts);
        endTime = System.nanoTime();
        long durationStat = endTime - startTime; // Duration in nanoseconds

        System.out.println(companyStatistics.getMeanInternship());
        System.out.println(companyStatistics.getMeanWage());
        System.out.println(companyStatistics.getMedianInternship());
        System.out.println(companyStatistics.getMedianWage());

        try {
            FileWriter fw = new FileWriter("wyniki.txt", true);
            PrintWriter pw = new PrintWriter(fw);
            pw.printf("%d %d %d\n", threadCounts, durationGen, durationStat);
            pw.close();
            fw.close();
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
