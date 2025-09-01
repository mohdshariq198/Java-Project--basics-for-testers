package com.assignment;


import java.util.Scanner;

public class SearchIntegerValueArray {
    public static void main(String[] args) {
        int[] arr={90,1,67,45,45,50,33,12,100};
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the number to search:");
        int searchvalue=s.nextInt();
        boolean found=false;
        for(int n: arr){
            if(n==searchvalue){
                found=true;
                        break;
            }
        }
        if (found) {
            System.out.println("Search Succefully");
        }
        else {
            System.out.println("Search Unsuccessfuly");
        }
        }
    }

