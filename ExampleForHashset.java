package com.collections;

import java.util.HashSet;

public class ExampleForHashset {
    public static void main(String[] args) {
        HashSet<String> s =new HashSet<>();
        s.add("Java");
        s.add("Python");
        s.add("C#");
        s.add("Java"); // java is duplicate so it will print only one
        s.add("JavaScript"); // Add one more string variable
        System.out.print(s);
//        HashSet<Integer> s1 = new HashSet<>();
//        s1.add(5);
//        s1.add(10);

//        System.out.print("\nEnter the Number: ");
//        System.out.print(s1);

        HashSet<String > s3= new HashSet<>();
        s3.add("Salanium");
        s3.add("webdriver");
        s3.add("Cypress");
        s3.add("Playwright");
        s3.add(null);
        s3.add(null);// it allow only one null value
        //Add two set in one
        s.addAll(s3);
        System.out.print(s);

    }
}
