package com.assignment;


import java.util.Scanner;

public class NumberSeriesMenu {
    public static void main(String[] args) {
        int choice;
        Scanner s = new Scanner(System.in);

        do {
            System.out.println("Menu");
            System.out.println("1. Print the number series patter:");
            System.out.println("2. Print Reverse Alphabet Pattern");
            System.out.println("3. Exit");
            System.out.println("Enter any value (1 or 2 0r 3):");
            choice=s.nextInt();



            switch (choice) {
 //              case 1:
             //       printNumberSeries();
//                    int arr[]= {1,2,3,4,5,6,7,8,9,10};
//                    int count=0;
//                    for (int i = 0; i <5; i++) {
//                        for (int j = 0; j < i; j++) {
//                            System.out.println(arr[count] + " ");
//                            count++;
//                        }
//                        System.out.println(" ");
//                    }
                case 1:
                    int arr[]={1,2,3,4,5,6,7,8,9,10};
                    int count=0;
                    for (int i = 0; i <5; i++) {

                        for (int j = 0; j <i; j++) {

                            System.out.print(arr[count] + " ");
                            count++;
                        }
                        System.out.println(" ");
                  }
                   break;
//                case 2:
                // printReverseAlphabet();
//                    char arrx[]= {'Z','Y','X','W','V'};
//
//                    for (int i=0; i<arrx.length; i++ ) {
//
//                        for (int j=0; j<=i; j++) {
//
//                            System.out.println(arrx[j]+ " ");
//                        }
//                        System.out.println(" ");
//                    }
//                    break;
                case 2:

                    char carr[]={'Z','Y','X','W','V'};

                    for (int i = 0; i < carr.length; i++) {

                        for (int j = 0; j <= i; j++) {

                            System.out.print(carr[j]+"  ");
                        }
                        System.out.println(" ");
                    }
                    break;
                case 3:
                    System.out.println("Exiting from the program");
                    break;
                default:
                    System.out.println("Invalid Number, Enter correct number");
            }

        }
       while (choice != 3);
    }


//    private static void printReverseAlphabet() {
//        //output: Z, ZY, ZYX, ZYXW,ZYXWV, ZYXWVU, ZYXWVUT
//        System.out.println("\nPrint Reverse Alphabet Pattern:");
//        for (int i = 1; i <= 7; i++) {
//            char ch = 'Z';
//
//            for (int j = 1; j <= i; j++) {
//                System.out.println(ch);
//                ch--;
//            }
//            System.out.println();
//        }
//    }
//
//    private static void printNumberSeries() { // 1,23,456,78910
//        System.out.println("\nNumber series pattern:");
//        int num = 1;
//
//        for (int i = 1; i <= 4; i++) {  //till 4 rows,i= number per rows
//            for (int j = 1; j <= i; j++) {
//                System.out.println(num);
//                num++;
//            }
//            System.out.println();
//        }
//
//    }
}