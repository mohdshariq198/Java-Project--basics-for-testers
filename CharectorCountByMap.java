package com.collections;

import java.util.HashMap;
import java.util.Map;

public class CharectorCountByMap {
    public static void main(String[] args) {
        String str = "Inconvenience"; //"Selenium";
        
        Map<Character, Integer> map= new HashMap<>();
        
        for (char ch:str.toCharArray()) //ch=s
        {
            if (map.containsKey(ch)) //s,e
            {
                map.put(ch, map.get(ch)+1);//e=2, ,,map.get(e)=1
            }
            else {
                map.put(ch, 1);//s=1, e=1, l=1
            }
        }
        System.out.println(map);
        System.out.println("Characters that appears more than one with their count: ");
        for (Map.Entry<Character, Integer> entry:map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + "=" +entry.getValue());
            }
        }
    }
}
