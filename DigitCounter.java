package com.shariq;

import java.util.Scanner;

public class DigitCounter {
    public static void main(String[] args) {
        Scanner s =new Scanner(System.in);
        System.out.println("Enter the the numbers: ");
        int number= s.nextInt();
       // int n=29;
//        int i=0;
//        while (number>0) //if the condition false it will come ot from the loop
//        {
//            number=number/10;//43256/10=4325, 4325/10=432, 432/10=43,43/10=4, 4/10=0.4
//            i++;//1,2,3,4,5
//        }
//        System.out.println("Number of digits present:" +i);
//Sum of two digit
        //int sum=0;
        int sum=0;
//        if (number<0){
//             number=-number;

 //       }
        while (number>0)
        {
           sum =sum+number%10;//9,2
           // sum=sum+number;
            number=number/10;//2
        }
        System.out.println("Sum of the digits: " +sum);

    }
}
