package com.assignment2;

public class Eigle  extends Birds {
    public Eigle(String name, int age) {
        super(name, age, "Calls");
    }

    public void fly() {
        System.out.println(name + " is flying in the sky!");
    }
}
