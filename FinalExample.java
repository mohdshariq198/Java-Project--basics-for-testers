package com.shariq;

public class FinalExample {
    public void add(int a, int b)
    {
        int c=a+b;
        System.out.println(c);
    }
    public void add(int x, int y, int z)
    {
        int l= x*y*z;
        System.out.println(l);
    }
    public static void main(String[] args) {
       //final int a=10;
       //a=20;//System.out.println(a);
        FinalExample f=new FinalExample();
        f.add(2,3);
        f.add (1,8,9);



    }
}
