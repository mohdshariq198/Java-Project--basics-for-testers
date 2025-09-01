// Problem Statement 5:
//Design a class to overload a function SumSeries():
//
//as follows
//SumSeries():
//
//To accept a number and check and display whether it is an Accrim number(just a name given) : Accrim
//Number is that number which is divisible by its some of digits example consider the number 126 sum of
//digits is 1 + 2 + 6 is equal to 9 and 126 is divisible by 9
//
//SumSeries():
//To accept a number and print the summation of even digits and odd digits
//Example: 1345678
//Sum1=1+3+5+7=
//Sum2=4+6+8=

package com.assignment2;

public class NumberSeries {
    // Method 1: Check if number is an Accrim number
    void SumSeries(int num) {
        int sum = 0, temp = num;

        while (temp > 0) {
            sum += temp % 10;
            temp /= 10;
        }

        if (num % sum == 0) {
            System.out.println(num + " is an Accrim Number (divisible by sum of digits: " + sum + ")");
        } else {
            System.out.println(num + " is NOT an Accrim Number (sum of digits: " + sum + ")");
        }
    }

    // Method 2: Sum of even and odd digits separately
    void SumSeries(long num) {
        int evenSum = 0, oddSum = 0;
        long temp = num;

        while (temp > 0) {
            int digit = (int)(temp % 10);
            if (digit % 2 == 0)
                evenSum += digit;
            else
                oddSum += digit;
            temp /= 10;
        }

        System.out.println("Sum of odd digits: " + oddSum);
        System.out.println("Sum of even digits: " + evenSum);
    }

    // Main method for testing
    public static void main(String[] args) {
        NumberSeries obj = new NumberSeries();

        // Test for Accrim number
        obj.SumSeries(126);  // Output: Accrim number

        System.out.println();

        // Test for even/odd digit sum
        obj.SumSeries(1345678L);  // Output: odd = 16, even = 18
    }
}
