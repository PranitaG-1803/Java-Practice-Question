package org.example.arrays;

import java.util.HashMap;
import java.util.Map;

public class OccurenceUsingHash {
    public static void main(String[] args) {
        int arr [] = {1,2,3,4,5,4,3,2,1,4,5,7,9,8,9,8,9,0,0,0,0,1,1,1,2,2,2,4,4,4,5,5,5,5};

        Map<Integer, Integer> countMap = OccurenceUsingHash(arr);


        System.out.println("Number of Occurences " + countMap);
    }
    public static Map< Integer, Integer> OccurenceUsingHash(int[]arr){
        Map< Integer, Integer> map = new HashMap<>();

        for ( int num : arr){
            map.put(num, map.getOrDefault(num, 0) +1);
        }
        return map;
    }
}
