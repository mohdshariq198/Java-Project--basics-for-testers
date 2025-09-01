//Problem Statement 1:
//Create a Java class named Person that includes the following:
//1. A String field named name.
//2. An int field named age.
//3. Create two constructors:
//o A default constructor that assigns "Unknown" to name and 0 to age.
//o A parameterized constructor that takes a String and an int as arguments
//to set the name and age fields.
//
//4. Write a method named displayInfo that prints out the name and age of the
//person.
//• Create two instances of the Person class: one using the default constructor and
//the other using the parameterized constructor.
//• Call the displayInfo method on both instances to see the output.

package com.assignment2;
//Create a Java class named Person that includes the following:
//1. A String field named name.
//2. An int field named age.
public class Person {
    private String name;
    private int age;


    //2-Dafualt Constructor example below
    public Person() {
        this.name = "Unknown";
        this.age = 0;
    }
    // 3. Parameterized constructor example below
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    // 4. Method to display information example below
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }


    // 5. Main method to test the class example below
    public static void main(String[] args) {
        // Creating instance using default constructor
        Person person1 = new Person();
        person1.displayInfo();


        // Creating instance using parameterized constructor
        Person person2 = new Person("Shariq", 30);
        person2.displayInfo();


    }
}


