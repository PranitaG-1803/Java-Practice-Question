package org.example;

public class SumAndCount {
    public static void main(String[] args) {
        int x = 567890;
        int count = 0;
        int sum = 0;
        while(x != 0) {
            int y = x % 10;
            sum = sum + y;
            x = x / 10;
            count++;
        }
        System.out.println(count);
        System.out.println(sum);
    }
}
