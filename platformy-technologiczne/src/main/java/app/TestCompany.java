package app;

import app.entity.Company;

public class TestCompany {
    public static void main(String[] args) {
        Company company = new Company();
        company.generateEmployees(100000, 4);
        System.out.println("Total employees: " + company.getEmployeeCount());
    }
}
