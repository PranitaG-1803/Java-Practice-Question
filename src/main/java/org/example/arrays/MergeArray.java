package org.example.arrays;

import java.util.Arrays;

public class MergeArray {
    public static void main(String[] args) {
        int[] arr1 = {2, 3, 5, 4, 1};
        int[] arr2 = {8, 7, 6, 10, 9};

        int[] mergedArray = new int[arr1.length + arr2.length];
        int index = 0;
        for (int i = 0; i < arr1.length; i++) {
            mergedArray[index++] = arr1[i];
        }

        for (int i = 0; i < arr2.length; i++) {
            mergedArray[index++] = arr2[i];

        }
        for (int i = 0; i < mergedArray.length; i++) {
            for (int j = 0; j < mergedArray.length - 1; j++) {
                if (mergedArray[j] > mergedArray[j + 1]) {
                    int temp = mergedArray[j];
                    mergedArray[j] = mergedArray[j + 1];
                    mergedArray[j + 1] = temp;
                }

            }
        }

        System.out.println("Sorted Merged array is: ");
        for (int i = 0; i < mergedArray.length; i++) {
            System.out.print(mergedArray[i] + " ");
        }

        System.out.println("Merged & Sorted: " + Arrays.toString(mergedArray));
        System.out.println("Largest: " + mergedArray[mergedArray.length - 1]);
        System.out.println("Second Largest: " + mergedArray[mergedArray.length - 2]);
        System.out.println("Third Largest: " + mergedArray[mergedArray.length - 3]);
        System.out.println("Smallest: " + mergedArray[0]);
        System.out.println("Second Smallest: " + mergedArray[1]);
    }

    }

