package com.shariq;

import java.util.Scanner;

public class FactorialNumber {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the Number: ");
       int num=s.nextInt();
       //int n=5;
       int f = 1;
        for (int i = 1; i <= num; i++) {
            f = f*i;
            //f  *= i;
        }
            System.out.println("Factorial of " +num+ " is: " +f);

        }
    }

