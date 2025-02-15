package com.crio.qcalc;

public class Debug {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int output = sum(a, b);
        System.out.println(output);
        geeting("Hi");
    }

    public static int sum(int num1, int num2){
        int result = num1 + num2 ;
        System.out.println(result);
        return result;
    }

    public static void geeting(String message){
        System.out.println("sending the greeting message");
        System.out.println(message);
    }
}