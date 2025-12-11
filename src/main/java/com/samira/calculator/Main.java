package com.samira.calculator;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World");
        Calculator calc= new Calculator();
        int result = calc.add(2,3);
        System.out.println("resultat = "+result);
    }
}