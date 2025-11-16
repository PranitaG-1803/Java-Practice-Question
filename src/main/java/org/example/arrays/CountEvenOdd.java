package org.example.arrays;

public class CountEvenOdd {
    public static void main(String[] args) {
        int a[] = {34, 67, 3, 23,56,78,100,55,77,78,79,45};
        int countodd= 0;
        int counteven =0;
        for(int i=0; i<a.length; i++){
            if(a[i] % 2 ==0){
                counteven++;

            } else {
                countodd++;
            }
        }
        System.out.println("Total even are: " +counteven);
        System.out.println("Total odd are: " +countodd);
        int oddArr[] = new int [countodd];
        int evenArr[] = new int [counteven];
        int oddIndex = 0;
        int evenIndex = 0;
            for(int i=0; i<a.length; i++){
                if(a[i] % 2 ==0){
                    evenArr[evenIndex] =a[i];
                    evenIndex++;
                } else {
                   oddArr[oddIndex] = a[i];
                   oddIndex++;
                }

            }
            System.out.println("Even numbers from array are: ");
            for (int i=0; i< evenArr.length; i++) {
                System.out.println(evenArr[i]);
            }
            System.out.println("Odd numbers from arrays are: ");
            for(int i=0; i<oddArr.length; i++){
                System.out.println(oddArr[i]);

        }
    }



}

