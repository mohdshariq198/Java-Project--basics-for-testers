package com.exception;

import java.io.IOException;

public class Exception2 {
    public static void main(String[] args) {

    }
    public static void info() throws IOException
    {
        System.out.println("hello");
        throw new IOException();
    }
}
