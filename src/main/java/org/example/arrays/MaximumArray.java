package org.example.arrays;

public class MaximumArray {
    public static void main(String[] args) {
        int a[] = {10,19,85,56,78,99,80,34};
        int max = a[0];
        int min = a[0];
        for(int i=0; i<a.length; i++){
            if(a[i] > max)
            {
            max = a[i];
            }
            if(a[i] < min)
            {
                min = a[i];
            }
        }
        System.out.println("Maximum number in the array is " +max);
        System.out.println("Minimum number in the array is " +min);

    }
}
