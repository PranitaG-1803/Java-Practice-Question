package org.example.arrays;

public class SumArrays {
    public static void main(String[] args) {
        int a[] = {34, 67, 3, 23,56,78};
        int countodd= 0;
        int counteven =0;
        for(int i=0; i<a.length; i++){
         if(a[i] % 2 ==0){
             counteven++;

         } else {
            countodd++;
         }

        }
        System.out.println("Count of even numbers is" +counteven);
        System.out.println("Count of odd numbers is " +countodd);

    }
}
