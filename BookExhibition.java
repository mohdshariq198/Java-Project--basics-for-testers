//Problem Statement 4:
//Define a class named BookExhibition with the following description:
//Instance variables :
//String Lname - stores the name of the book
//Double price -stores the price of the book
//Member methods:
//Default constructor to initialize the data members.
//DataInput(): To input and store the name and price of the books
//FinalPrice(): To calculate the price after the discount. Discount is calculated based on the following
//criteria
//Price: Discount:
//Price less than or equal to 10000 10%
//More than 10000 205
//Display(): To display the name and price of the book after discount
//Write a main method to create an object of the class and call the methods

package com.assignment2;

import java.util.Scanner;

public class BookExhibition {
    // Instance variables
    String Lname;
    double price;
    double finalPrice;

    // Create Constructor (Default constructor)
    public BookExhibition() {
        Lname = " ";
        price = 0.0;
        finalPrice = 0.0;
    }
    // Method to input name and price
    public void DataInput() {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter book name: ");
        Lname = s.nextLine();

        System.out.print("Enter book price: ");
        price = s.nextDouble();
    }
    // Method to calculate final price after discount
    public void FinalPrice() {
        if (price <= 10000)
        {
            finalPrice = price - (price * 0.10); // 10% discount
        }
        else
        {
            finalPrice = price - (price * 0.20); // 20% discount
        }
    }
    // Method to display name and final price
    public void DisplayInfo() {
        System.out.println("Book Name: " + Lname);
        System.out.println("Price after discount: ₹" + finalPrice);
    }

    // Main method to run the program
    public static void main(String[] args) {
        BookExhibition book = new BookExhibition();
        book.DataInput();
        book.FinalPrice();
        book.DisplayInfo();
    }
}
