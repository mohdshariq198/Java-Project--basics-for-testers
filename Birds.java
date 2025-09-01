package com.shariq;

public class Birds implements Flyable {
    @Override
    public void fly() {
        System.out.println("Birds are flying");
    }

    @Override
    public void speek() {
System.out.println("Parraets can speed");
    }
    public void displayeinfo() {
        System.out.println("this is class method");
    }
}
