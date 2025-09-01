package com.collections;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class ExampleLinkedHashMap {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> std = new LinkedHashMap<>();
        std.put(1, "Alice");
        std.put(2, "Shariq");
        std.put(null, "Yash");
        std.put(4, null);
        System.out.println(std);
        System.out.println("Student with ID 1 is :" + std.get(1));
//
//
//        for (Map.Entry<Integer, String> entry : std.entrySet()) {
//            System.out.println("Student ID: " + entry.getKey() + ", Name: " + entry.getValue());

            TreeMap<Integer, String> std1 = new TreeMap<>();
            std1.put(1, "Alice");
            std1.put(2, "Shariq");
            //std1.put(null, "Yash");// if the key is null it give null pointer exception
            std1.put(3, "Shaariq");
            std1.put(4, null);
            System.out.println(std1);


        }
    }

