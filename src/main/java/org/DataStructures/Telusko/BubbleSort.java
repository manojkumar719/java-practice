package org.DataStructures.Telusko;

import java.time.LocalDateTime;
import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        long startTime = System.nanoTime();
        int[] a = {9,5,2,6,17,4,12,15,10,7};
        for (int i=0;i<a.length;i++){
            for(int j=0;j<a.length-i-1;j++)
                if(a[j]>a[j+1]) {
                    int temp = a[j];
                    a[j]=a[j+1];
                    a[j+1] = temp;
                }
        }
        long endTime = System.nanoTime();
        long duration = endTime-startTime;
        System.out.println("Sorted Array - "+ Arrays.toString(a));
        System.out.println("\n--- Time Analysis ---");
        System.out.println("Start time (ns) : " + startTime);
        System.out.println("End time (ns)   : " + endTime);
        System.out.println("Time taken (ns) : " + duration);
        System.out.println("Time taken (ms) : " + duration / 1000000.0);
    }
}
