package org.example;

import java.time.LocalDate;
import java.util.ArrayList;


public class Customer extends Person {
    private int customerId;
    private ArrayList<Product> checkoutCart = new ArrayList<>();
    private static int lastCustomerId = 0;

    public Customer(String name, LocalDate dateOfBirth) {
        super(name, dateOfBirth);
        lastCustomerId++;
        this.customerId = lastCustomerId;
        this.secret = 1234;
    }

    public int getCustomerId() { return customerId; }

    public ArrayList<Product> getCheckoutCart() { return checkoutCart; }
    public void addProductToCart(Product product) {
        checkoutCart.add(product);
    }

    @Override
    public void introducePerson() {
        System.out.println("Jag är en kund. Namn: " + getName() +
                ", Kund-ID: " + customerId +
                ", Född: " + getDateOfBirth());
    }
}
