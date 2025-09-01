package com.exception;

import java.util.Scanner;

public class ExampleException {
    public static void main(String[] args) {
//        System.out.println("1");
//        System.out.println("2");
//        System.out.println("3");
//        System.out.println("10/0");//Arithmatic
//        System.out.println("4");
//        System.out.println("5");


//        String s=null;
//        System.out.println(s.length());

 //Input index exception
//        Scanner s=new Scanner(System.in);
//        System.out.println("Enter the number");
//        int n = s.nextInt();
//        System.out.println(n);

        // String Index Out Of Bounds Exception
//        String s ="Java";
//        char c = s.charAt(10);
//        System.out.println(c);

        // You get a NumberFormatException when you try to convert a string to a numeric type (like int, double), and the string is not properly formatted as a number.

        System.out.println("1");
        System.out.println("2");
        System.out.println("3");
        System.out.println("4");
        try {
            System.out.println(10/0);
        }
//        catch (NullPointerException e)
//        {
//            System.out.println("Null point");
//        }
        //catch (ArithmeticException e)
                catch (Throwable e)
        {
            System.out.println("don't devide by zero");
        }
        finally {
            System.out.println("final block");
        }

        System.out.println("5");
    }
}

