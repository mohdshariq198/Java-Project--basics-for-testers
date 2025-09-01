package com.shariq;

import java.util.Scanner;

public class LargestNumber {
    public static void main(String[]arg){
        Scanner s=new Scanner(System.in);

        System.out.print("Enter the first number: ");
        int a=s.nextInt();
        System.out.print("Enter the second number: ");
        int b=s.nextInt();
        System.out.print("Enter the third number: ");
        int c=s.nextInt();
//largest number
        int largest;

        if (a >= b && a >= c) {
            largest = a;
        } else if (b>= a && b >= c) {
            largest = b;
        } else {
            largest = c;
        }
// Display the result
        System.out.println("The largest number is: " + largest);
       // if ((a>b)&&(a>b))
      //  {
           // System.out.println(+n "Largest number");
      //  }



    }
}

