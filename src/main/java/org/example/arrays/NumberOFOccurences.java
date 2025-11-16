package org.example.arrays;

public class NumberOFOccurences {
    public static void main(String[] args) {
        int a[] = {9,8,9,7,6,9,8,0,4,5,0,8,7,6,4,5,8};
        int n = a.length;
        int count;
        for (int i=0; i<n; i++){
            count =1;
            for(int j= i+1; j<n ; j++){
                if(a[i] == a[j]){
                    count++;
                    a[j] = -1;
                }
            }
            if(a[i] != -1){
                System.out.println("Number " + a[i] + " occurs " + count + " times ");


            }

        }
    }

}
