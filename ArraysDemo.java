package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArraysDemo {
    public static void main(String[] args) {
        //declaring an array
//        int[] number={1,2,3};
//        int [] number2= {3,1,2};

//      Arrays.sort(number);
//        System.out.println(Arrays.toString(number));
       // int index= Arrays.binarySearch()
        //To compares the arrays
//        System.out.println("Array Equal ; " +Arrays.equals(number, number2));
// to fill the array in new array
        int [] fill = new int[5];
        Arrays.fill(fill, 1, 3, 25);
        System.out.println(Arrays.toString(fill));
        // to copy the array
        int [] original={1,2,3};
        int[] copy= Arrays.copyOf(original, 5);
        System.out.println(Arrays.toString(copy));
        // String Arrays
//        String[] fruits = ("Apple" , "Mango" , "graps");
//        System.out.println(Arrays.asList(fruits));
        // List Array
//        List<String> list=new ArrayList<String>();
//       list.add("Apple");
//        list.add("Mango");
//        list.add("Banana");
//        list.add("Pineapple");
//        System.out.println(list.size());
//        System.out.println(list);
//        list.set(1, "Orange");
//        // Multiple data type
//        List e = new ArrayList();
//        e.add(10);
//        e.add("hai");
//        e.add(10.2f);
//        e.add(null);
//        e.add(true);
//        e.add('A');
//        System.out.println(e);
//        System.out.println(e.indexOf(null));

        //data type wraper class
        List<Integer> e = new ArrayList<Integer>();
        e.add(10);
        e.add(20);
        e.add(70);
        e.add(40);
        e.add(50);
        System.out.println(e);
        e.add(30);
        System.out.println(e); //(My list will allow duplicate value
     System.out.println(e.size());
//     //get value from particuler index
        System.out.println(e.get(2)); //output=70
        e.remove( 5);
        System.out.println(e);
        e.add(2, 200);
        System.out.println(e);
        e.set(2,800);
        System.out.println(e);
        boolean b=e.contains(150);
        System.out.println(b);

        //to clear the list
       // e.clear();
//        System.out.println(e);//output=[]
//        //Index of method
        int index=e.indexOf(10);
        System.out.println(index);
        e.add(30);
        int index1 = e.lastIndexOf(30);
        System.out.println(index1);
        //copy one list to another list
       List<Integer> e1 = new ArrayList<>();
        e1.add(40);
        e1.add(50);
        e1.add(10);
        e1.add(100);
        e1.add(200);
        e1.removeAll(e);
        System.out.println(e1);
        e1.retainAll(e);//it will retail the commenn eliment from the list
        System.out.println(e1);//output= 40,100,200(Fist it will compare the list and removed the comman number and output will be from e1,

// iterate the elements from the list e
        for (int i=0; i<e.size(); i++)
        //for (Integer i:e)
        {
            System.out.println(e.get(i));
           // System.out.println(i);
        }
    }
    }

