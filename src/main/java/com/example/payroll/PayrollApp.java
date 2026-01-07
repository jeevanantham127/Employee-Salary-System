package com.example.payroll;

public class PayrollApp {

    public static void main(String[] args) {

        Employee emp1 = new FullTimeEmployee(101, "Ravi", 50000, 5000);
        Employee emp2 = new ContractEmployee(102, "Anita", 120, 400);

        processSalary(emp1);
        processSalary(emp2);
    }

    // polymorphism in action
    public static void processSalary(Employee emp) {
        emp.showDetails();
        System.out.println("Salary: " + emp.calculateSalary());
        System.out.println("----------------------");
    }
}
