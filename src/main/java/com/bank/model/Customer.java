package com.bank.model;

public class Customer {
    private int customerId;
    private String name;


    public Customer(int customerId, String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be null or blank");
        }
        this.name = name;
        this.customerId = customerId;


    }


    public int getCustomerId() {
        return customerId;
    }


    public String getName() {
        return name;

    }

}