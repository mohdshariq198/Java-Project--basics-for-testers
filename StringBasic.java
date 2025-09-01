package com.shariq;



public class StringBasic {
    public static void main(String[] args) {
        String str="collection";
        System.out.println(str);
    char ch=str.charAt(9);
    System.out.println("Charector at 5thindex is:" +ch);
    String str1="Collections";
    boolean b=str.equalsIgnoreCase(str1);
    System.out.println(b);
    Boolean b1=str.equalsIgnoreCase(str1);
    System.out.println(b1);
    String s="Hellow welcome to java program";
    boolean containsexample=s.contains("java");
    System.out.println(containsexample);
    System.out.println(s.toUpperCase());
    System.out.println(s.toLowerCase());
        String[] words=s.split(  " ");
        for (String s1:words)
        {
            System.out.println(s1);
        }
          int index=str.indexOf("i");
        System.out.println(index);
        int lastindex=str.lastIndexOf( "c");
        System.out.println(lastindex);//5
        String s1="Hello World";
        String newstr=s1.replace( "World", "Java");
        System.out.println(newstr);//Hello Java

        boolean startwithindex=s1.startsWith("Hello");
        System.out.println(startwithindex);
        String string1=" ";
        boolean emstr=string1.isEmpty();
        System.out.println(emstr);//false

        //A-Z-->65 to 90
        //a-z
//        ch=c='M';
//        int n1=c;
//        System.out.println(n1);

    }
}
