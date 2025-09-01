package com.shariq;

public class ExampleForLoopCondition {
    public static void main(String[] args) {
       // for (int i = 1; i<180; i++)
       // {
       //     System.out.println(i);
      //  }
//If the condition is true and false and print only 3 number then
        for (int i=1; i<=5; i++)
        {
            if (i==3){
                continue;
            }
            System.out.println(i);
        }

    }
}
