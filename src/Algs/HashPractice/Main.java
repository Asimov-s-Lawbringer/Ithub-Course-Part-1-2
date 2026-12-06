package Algs.HashPractice;

import java.util.HashMap;

public class Main {
    static void main() {
        int [] testArray = new int[4];
        testArray[0]= 2;
        testArray[1]= 11;
        testArray[2]= 15;
        testArray[3]= 7;

        int target = 9;

        HashMap <Integer, Integer> int_maps = new HashMap<>();

        for (int i = 0; i < testArray.length; i++ ){
            int diff = target - testArray[i];// 7 -2 -6
            int_maps.put(diff,i); //70 -21 -62 23

            if (int_maps.containsKey(testArray[i])){ //7
                System.out.println(int_maps.get(testArray[i])); //0
                System.out.println(i); //3
            }
        }
    }
}
