package org.DataStructures.Telusko;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {
        int[] a = {9,5,2,6,17,4,12,15,10,7};
        System.out.println("Enter a value for Binary searching - ");
        Scanner sc=new Scanner(System.in);
        int key = sc.nextInt();
        boolean flag=false;
        Arrays.sort(a);
        int start = 0, end = a.length-1;
        int index = 0;
        while(start <= end){
            int mid = (end+start)/2;
            if(a[mid] == key){
                index = mid+1;
                flag = true;
                break;
            }
            if(key<a[mid])
                end = mid-1;
            else
                start = mid+1;
        }
        if(flag)
            System.out.printf("Element found in %d position in Array- %s",index, Arrays.toString(a));
    }
}
