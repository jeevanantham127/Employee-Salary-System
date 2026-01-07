package com.example.payroll;

public class FullTimeEmployee extends Employee {

    private double monthlySalary;
    private double bonus;

    public FullTimeEmployee(int id, String name, double monthlySalary, double bonus) {
        super(id, name); // call parent constructor
        this.monthlySalary = monthlySalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary + bonus;
    }
}
