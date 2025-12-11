package com.samira.calculator;

public class Calculator {
    public int add(int a, int b){
    return a+b;
}
    public int divide(int opG , int opD){
        int resultat;
        if(opD != 0){
           resultat = opG/opD;
        }
        else return -1;
    return (resultat) ;
    }
}
