package com.example.payroll;

public abstract class Employee {

    protected String name;
    protected int id;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // abstract method (must be implemented by child classes)
    public abstract double calculateSalary();

    public void showDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}
