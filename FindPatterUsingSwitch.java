package com.assignment;

import java.util.Scanner;

public class FindPatterUsingSwitch {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int choice;
        //int choice= s.nextInt();
        do {
            //display the menu
            System.out.println("\nMenu:");
            System.out.println("1. Print Alphabet Pattern");
            System.out.println("2. Print Star (*) Pattern");
            System.out.println("3. Print Numerical Pattern");
            System.out.println("4. Print Reverse Number Pattern");
            System.out.println("5. Exit");
            System.out.println("Enter your choice(1, 2,...5):");
            choice = s.nextInt();

           switch (choice) {

                case 1:
                    char carr[]={'A','B','C','D','E'};
                    for (int i = 0; i < 5; i++) {
                        for (int j = 0; j <= i; j++) {
                            System.out.print(carr[j]+"  ");
                        }
                        System.out.println(" ");
                    }
                    break;

                case 2:
                    for (int i = 0; i < 5; i++) {
                        for (int j = 0; j <= i; j++) {
                            System.out.print(" * ");
                        }
                        System.out.println(" ");
                    }
                    break;

                case 3:
                    for (int i = 0; i < 5; i++) {
                        for (int j = 0; j <= i; j++) {
                            System.out.print((i+1)+" ");
                        }
                        System.out.println(" ");
                    }
                    break;


                case 4:
                    for (int i = 5; i > 0; i--) {
                        for (int j = 5; j >= i; j--) {
                            System.out.print((j) + " ");
                        }
                        System.out.println(" ");
                    }
                    break;

                case 5:
                    System.out.println("Exiting the programm!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose 1 or 2.");
            }

        } while (choice != 5);

    }
//////method to print reverse number
//    private static void printReverseNumberPattern()
//    {
//        System.out.println("Reverse Number Pattern:");
//        for (int i = 5; i >0; i--) {
//            for (int j =5; j >=i; j--) {
//                System.out.print((j)+" ");
//            }
//
//            System.out.println();
//        }
//    }
//
//    private static void printStartPattern()
//    {
//        System.out.println("\nStart Pattern:");
//        for (int i = 0; i < 5; i++)
//        {
//            for (int j=0;  j <= i; j++)
//            {
//                System.out.println("*");
//            }
//            System.out.println();
//        }
//    }
//
//    private static void printNumericalPattern()
//    {
//        System.out.println("\nNumerical Pattern:");
//        for (int i = 0; i < 5; i++)
//        {
//            for (int j=0;  j <= i; j++)
//            {
//                System.out.println(j+1);
//            }
//            System.out.println();
//        }
//    }
//
//    private static void printAlphabetPattern()
//    {
//        System.out.println("\nAlphabet Pattern:");
//        for (int i = 0; i <= 5; i++)
//        {
//            for (char j='A';  j < 'A' +i; j++)
//            {
//                System.out.println(j+ " ");
//            }
//            System.out.println();
//        }
//    }


}

