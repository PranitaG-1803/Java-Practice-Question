package org.example;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number");
        Long n = sc.nextLong();
        Long Fact = 1L;


        for (Long i = 1L; i <= n; i++) {
            Fact = Fact * i;

        }
        System.out.print(" Factorial of the given number is " +Fact);
    }
}
