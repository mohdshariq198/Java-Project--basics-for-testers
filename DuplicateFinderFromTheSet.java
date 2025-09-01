package com.collections;

import java.util.HashSet;
import java.util.Set;
public class DuplicateFinderFromTheSet {
    public static void main(String[] args) {

        int[] arr = {1,1,3, 2, 3, 2, 4, 1, 5};

        HashSet<Integer> T1 = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : arr) {
            if (!T1.add(num)) {
                // If add returns false, it's a duplicate
                duplicates.add(num);
            }
            else
            {
                T1.add(num);
            }
            System.out.print("Without Duplicated Value: " +T1);
            System.out.println("\nDuplicate values: " + duplicates);
        }
    }
}

