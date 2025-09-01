// Problem Statement 2:
//Design a class to overload a method number() as follows:
//a. Void Number(int num, int d)-To count and display the frequency of a digit in a number
//Example:
//Num=1456558805
//d=5
//b. Void Number (int n1)—To find and display the sum of even digits of a number.
//
//Example:
//N1=289156

package com.assignment2;

import java.util.Scanner;

public class SumOfDigitNumberCount {
    // a. Count and display frequency of digit d in number num
//    public void number(int num, int d) {
//        int count = 0;
//        int originalNum = num;
//        while (num > 0) {
//            int digit = num % 10;
//            if (digit == d) {
//                count++;
//            }
//            num /= 10;
//        }
//        System.out.println("Digit " + d + " occurs " + count + " times in " + originalNum);
//    }
//
//
//    // b. Find and display sum of even digits of number n1
//    public void number(int n1) {
//        int sum = 0;
//        int originalNum = n1;
//        while (n1 > 0) {
//            int digit = n1 % 10;
//            if (digit % 2 == 0) {
//                sum += digit;
//            }
//            n1 /= 10;
//        }
//        System.out.println("Sum of even digits in " + originalNum + " is " + sum);
//    }
//
//
//    // Main method to take user input and test both methods
//    public static void main(String[] args) {
//        Scanner s = new Scanner(System.in);
//        SumOfDigitNumberCount dp = new SumOfDigitNumberCount();
//
//
//        // Input for counting digit frequency
//        System.out.print("Enter a number to search in: ");
//        int num = s.nextInt();
//        System.out.print("Enter the digit to count: ");
//        int d = s.nextInt();
//        dp.number(num, d); // Call overloaded method 1
//
//
//        // Input for summing even digits
//        System.out.print("Enter a number to sum even digits: ");
//        int n1 = s.nextInt();
//        dp.number(n1); // Call overloaded method 2
//
//    }
    public void number(int num, int d)
    {
        int rem=d, res,count=0,act=num;
        while(num>0)
        {
            res=num%10;
            num=num/10;

            if(res==rem) {
                count++;
            }

        }
        System.out.println("Count of  "+d+ "   in  "+ act+"= "+count);

    }

    public void number(int num1)
    {
        int rem=num1, res,count=0;
        String ns=new String(num1+"");
        int nsl=ns.length();
        int arr[]=new int[nsl];
        int i=0,sum=0;
        while(num1>0)
        {
            res=num1%10;
            num1=num1/10;

            if(res%2==0) {
                arr[i]=res;
                i++;
                sum=sum+res;
                count++;
            }

        }
        System.out.print("Even digits from  "+rem+"  =  ");

        for(int j=0;j<i;j++)
        {
            System.out.print(arr[j]+"  ");
        }
        System.out.println();
        System.out.println("Sum of even digits in  "+ rem+"= "+sum);
    }
    public static void main(String[] args) {
        SumOfDigitNumberCount dn=new SumOfDigitNumberCount();
        dn.number(1456558805,5);
        dn.number(1456558805);
    }

}


