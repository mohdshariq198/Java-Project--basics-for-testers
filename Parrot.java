package com.assignment2;

public class Parrot extends Birds {
    public Parrot(String name, int age) {
        super(name, age, "Squawk");
    }

    public void mimic() {
        System.out.println(name + " is mimicking human speech!");
    }
}


