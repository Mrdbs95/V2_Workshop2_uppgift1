package org.example;

import java.time.LocalDate;


public class Employee extends Person {
    private int employeeId;
    private double salary;
    private static int nextEmployeeId = 0;

    public Employee(String name, LocalDate dateOfBirth, double salary) {
        super(name, dateOfBirth);
        nextEmployeeId++;
        this.employeeId = nextEmployeeId;
        this.salary = salary;
        this.secret = 5678;
    }

    public int getEmployeeId() { return employeeId; }
    public double getSalary() { return salary; }

    @Override
    public void introducePerson() {
        System.out.println("Jag är en anställd. Namn: " + getName() +
                ", Employee-ID: " + employeeId +
                ", Lön: " + salary +
                ", Född: " + getDateOfBirth());
    }
}


