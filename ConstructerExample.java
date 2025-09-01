package com.shariq;

public class ConstructerExample {
    ConstructerExample()
    {
        //this(a:5, b:9);
      System.out.println("I am default constructer");

    }
    ConstructerExample(int a, int b)
    {
        System.out.println(a+b);
    }

        ConstructerExample (int x, int y, int z)
        {
            this ();
        System.out.println(x*y*z);

    }


    public static void main(String[]args) {
        ConstructerExample c=new ConstructerExample(5,8);
        //ConstructerExample c1= new ConstructerExample();
        ConstructerExample c2=new ConstructerExample(7,8,0);

    }
}
//before