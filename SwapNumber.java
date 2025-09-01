package com.assignment;

import java.util.Scanner;


public class SwapNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner((System.in));

        System.out.println("Enter the value of (a):");
        int a =s.nextInt();

        System.out.println("Enter the value of (b):");
        int b =s.nextInt();

       System.out.println("\nBefore Swaping:");
       System.out.println("a= "+a+", b= "+b);

        // Swaping using by 3rd value
        int temp =a;
        a=b;
        b=temp;

        System.out.println("\nAfter Swaping:");
        System.out.println("a= "+a+", b=" +b); //here +a concatenate the value of a and +b concatenate the value of b

    }
}
