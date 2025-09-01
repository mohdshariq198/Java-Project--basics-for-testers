package com.shariq;

public class ExampleForStringBuffer {
    public static void main(String[] args) {
        StringBuilder sb= new StringBuilder("Hello");
        System.out.println(System.identityHashCode(sb));//to check the memory loaction before append
        sb.append("Java");
System.out.println(sb);
    System.out.println(System.identityHashCode(sb));//To check the memory location after append

        sb.replace( 0, 5, "H1"); //replace method
        System.out.println(sb);

        sb.reverse();//reverse method
        System.out.println(sb);
        sb.delete(2,6); //delete some charectors from 2nd index to 6 index
        System.out.println(sb);
    }
}
