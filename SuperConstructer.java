package com.shariq;

public class SuperConstructer extends ConstructerExample{
    SuperConstructer()
    {
       // super(7, 8);
        System.out.println("This is child class constructer");
        System.out.println("Automation Testing");

    }
    SuperConstructer(int i, int j)
    {
     //   super(7,8,2);
        System.out.println(i*j);
    }

    public static void main(String[] args) {
        SuperConstructer su=new SuperConstructer();
        SuperConstructer su1=new SuperConstructer(5, 7);
    }
}
