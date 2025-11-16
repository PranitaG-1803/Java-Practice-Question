package org.example;

import java.util.Scanner;

public class Oddnumber {
    public static void main(String[] args) {
        int i;
        int sum = 0;
        for (i = 10; i < 100; i++) {
            if (i % 2 != 0) {
                if (i < 50) {
                    sum = sum +i;
                }
                System.out.println(sum);
            }
        }
    }
}
