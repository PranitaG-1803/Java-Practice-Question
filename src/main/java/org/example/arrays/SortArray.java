package org.example.arrays;

public class SortArray {
    public static void main(String[] args) {
        int arr[] = {5,3,7,8,9,20,45,34};
        System.out.println("Original Array: " );
        for(int i=0; i<arr.length; i++)
            System.out.print(arr[i] + " ");


        int temp = 0;
        for (int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if (arr[i] > arr[j]){
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.print("\nSorted Array :");
        for(int i=0; i<arr.length; i++)
            System.out.print(arr[i] + " ");

    }
}
