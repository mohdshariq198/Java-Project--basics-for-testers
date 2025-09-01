package com.shariq;

import java.util.Scanner;

public class ExampleForIFStatement {
    public static void main(String[]arg) {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter theNumber-");
        int n=s.nextInt();
        if(n%2==0)
        {
            System.out.println("Given number is Even");
        }
        else if (n%2==1)
        {
            System.out.println("Given number is Odd");
        }
        else
        {
            System.out.println("Invalid Number");

        }
    }
}
