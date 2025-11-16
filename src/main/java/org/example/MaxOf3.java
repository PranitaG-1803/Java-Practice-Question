package org.example;

public class MaxOf3 {
    public static void main(String[] args) {
        int a = 100;
        int b = 100;
        int c = 100;
        if(a>b && a>c){
            System.out.println("a is Max");
        } else if (b>a && b>c){
            System.out.println("b is MAx");
        } else {
            System.out.println("c is Max");
        }
    }
}