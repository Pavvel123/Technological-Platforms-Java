package app;

import app.entity.Company;
import app.entity.CompanyStatistics;

public class TestCompany {
    public static void main(String[] args) {
        Company company = new Company();
        company.generateEmployees(10000000, 8);
        System.out.println("Total employees: " + company.getEmployeeCount());
        CompanyStatistics companyStatistics = new CompanyStatistics(company);
        companyStatistics.generateStatistics(4);
        System.out.println(companyStatistics.getMeanInternship());
        System.out.println(companyStatistics.getMeanWage());
        System.out.println(companyStatistics.getMedianInternship());
        System.out.println(companyStatistics.getMedianWage());
    }
}
