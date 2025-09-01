package com.collections;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class AddAndReverseList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> numbers = new ArrayList<>();

        // Input: Add values to the list
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " numbers:");
        for (int i = 0; i < n; i++) {
            numbers.add(sc.nextInt());
        }

        // Display original list
        System.out.println("Original List: " + numbers);

        // Reverse the list
        Collections.reverse(numbers);

        // Display reversed list
        System.out.println("Reversed List: " + numbers);
        System.out.println("Even numbers from the reversed list:");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
                //Sum of even number
//                int evenSum =0;
//                List<Integer> EvenNumbers= new ArrayList<>();
//              //  evenNumbers.add(num);
//                evenSum +=num;
//                System.out.print("sum of even Number: " +evenSum);

            }
        }
    }
}
