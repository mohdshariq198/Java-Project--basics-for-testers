package com.assignment;

import java.util.Scanner;

public class PalindromeStringOrNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter a String or Number:");
        String str = sc.nextLine();

        String reversed= "";
        for (int i = str.length()-1; i>=0; i--)
            reversed += str.charAt(i);

        if (str.equals(reversed) ) {

            System.out.println(str + " is a Palindrome.");
        }
        else {

            System.out.println(str + " is NOT a Palindrome.");
        }
    }
}
