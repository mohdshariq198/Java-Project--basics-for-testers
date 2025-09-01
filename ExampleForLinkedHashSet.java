package com.collections;

import java.util.LinkedHashSet;

public class ExampleForLinkedHashSet {
    public static void main(String[] args) {
        LinkedHashSet<String> fruits= new LinkedHashSet<>();
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add(null);
        System.out.print(fruits);
    }
}
