package com.collections;

import java.util.ArrayList;
import java.util.Set;
import java.util.TreeSet;

public class ExampleForTreeSet {
    public static void main(String[] args) {
//        TreeSet<Integer> t= new TreeSet<>();
//        t.add(1);
//        t.add(2);
//        t.add(10);
//        t.add(12);
//        t.add(10); //Don't allow the duplicate
//        t.add(3);
//       // t.add(null);// will get the null pointer exception
//        System.out.print(t); // it will print in acsending order

        //convert the array list to the tree set
        //Input: 3,5,7,1,3,8,7
        //output: 1,3,5,7,8

        ArrayList<Integer> t2= new ArrayList<>();
        t2.add(3);
        t2.add(5);
        t2.add(7);
        t2.add(1);
        t2.add(3);
        t2.add(8);
        t2.add(7);
        System.out.print(t2);

        TreeSet<Integer> t4=  new TreeSet<>(t2);

        System.out.print("\nTreeSet (Sorted ascending order, no Duplicate): " +t4);


    }
}
