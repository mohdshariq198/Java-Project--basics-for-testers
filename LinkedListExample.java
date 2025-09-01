package com.collections;

import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();
        list.add("Java");
        list.add("Javascript");
        System.out.println(list);
        list.addFirst( "TypeScript");
        list.addLast( "Dot Net");

        System.out.println(list);
//Linked list is a linear data structure
    }
}
