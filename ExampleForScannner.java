package com.shariq;

import java.util.Scanner;

public class ExampleForScannner {
    public static void main(String[]arg) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter your name:");
        String name=s.nextLine();
        System.out.println("Enter the age;");
        int age=s.nextInt();
        System.out.println("Employees Name is;"+name);
        System.out.println("Employees age is;"+age);

    }
}
