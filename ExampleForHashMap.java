package com.collections;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ExampleForHashMap {
    public static <map> void main(String[] args) {
        Map<Integer, String> mymap = new HashMap<>();
        mymap.put(1, "Java");
        mymap.put(2, "SQL");
        mymap.put(3, "Python");
        //take duplicate value
        mymap.put(4, "Java");
        mymap.put(1, "JavaScript");//javascrip, sql, python, java
        //Null value, allow multiple null value
        mymap.put(5, null);
        mymap.put(6, null);
        /// try to take key as null, it will allow only 1 null key
        mymap.put(null, "typrescrip");
        mymap.put(null, "C#");


        System.out.println(mymap);
        //print the particulaer value of the key
        System.out.println("The value for the key 3 is :" + mymap.get(3));
        System.out.println("The value for the key 6 is :" + mymap.get(6));
        System.out.println("The value for the key 5 is :" + mymap.get(5));
        System.out.println("The value for the key 1 is :" + mymap.get(1));

        //print only the key series
        Set<Integer> key = mymap.keySet();
        System.out.println(key);

        //Print only values
        Collection<String> val = mymap.values();
        System.out.println(val);

        //Entry set method, we get all the entry in this set
        Set<Map.Entry<Integer, String>> entry = mymap.entrySet();
        for (Map.Entry<Integer, String> map:entry){
                System.out.println(map) ;
                }
    }
}

