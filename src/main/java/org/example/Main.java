package org.example;

public class Main {

    public static int sumIntegers(int a, int b, int c){
        return a+b+c;
    }

    public static int subtractIntegers(int a, int b, int c){
        return a-b-c;
    }

    public static int productIntegers(int a, int b){
        return a*b;
    }

    public static void main(String[] args) {
        int a = 1;
        int b = 2;
        int c = 3;
        System.out.println(sumIntegers(a,b,c));
        System.out.println(subtractIntegers(a,b,c));
        System.out.println(productIntegers(b,c));
    }
}