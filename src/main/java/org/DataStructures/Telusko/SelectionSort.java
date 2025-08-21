package org.DataStructures.Telusko;

import java.util.Arrays;

public class SelectionSort {
    public static void main(String[] args) {
        long startTime = System.nanoTime();
        int[] a = {9,5,2,6,17,4,12,15,10,7};
        for(int i=0;i<a.length;i++){
            int less = i;
            for(int j=i;j<a.length;j++){
                if(a[j]<a[less]){
                     less = j;
                }
            }
            int temp = a[i];
            a[i] = a[less];
            a[less] = temp;
        }
        long endTime =System.nanoTime();
        long duration = endTime-startTime;
        System.out.println(Arrays.toString(a));
        System.out.println("Duraiton - "+duration);
        System.out.println("duration in ms - "+duration/1000000.0);
    }
}
