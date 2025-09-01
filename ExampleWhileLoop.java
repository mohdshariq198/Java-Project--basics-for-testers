package com.shariq;

public class ExampleWhileLoop {
    public static void main(String[] args) {
       int i=1;
        while(i<1)
        {
            System.out.println(i);
            i++;
        }
        do {
            System.out.println(i);
            i++; //1
        }while (i<1);
    }
}
//431->3 (logic for print 3 digit number