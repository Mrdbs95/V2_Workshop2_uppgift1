package org.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Customer c1 = new Customer("Alice", LocalDate.of(1990, 5, 10));
        Customer c2 = new Customer("Bob", LocalDate.of(1992, 8, 20));

        System.out.println("Customer 1 ID: " + c1.getCustomerId());
        System.out.println("Customer 2 ID: " + c2.getCustomerId());

        Employee e1 = new Employee("John", LocalDate.of(1988, 7, 22), 30000);
        Employee e2 = new Employee("Emma", LocalDate.of(1995, 1, 14), 32000);

        System.out.println("Employee 1 ID: " + e1.getEmployeeId());
        System.out.println("Employee 2 ID: " + e2.getEmployeeId());


        c1.introducePerson();
        e1.introducePerson();

    }
    int failtest = 1
    int failtest = 2
    int failtest = 3








}