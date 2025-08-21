package org.DataStructures.Telusko;

import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        int a[] = {9,5,2,6,17,4,12,15,10,7};
        System.out.println("Enter a value for Linear searching - ");
        Scanner sc=new Scanner(System.in);
        int key = sc.nextInt();
        boolean flag=false;
        int i;
        for(i=0;i<a.length;i++)
            if(a[i] == key) {
                flag = true;
                break;
            }
        if (flag)
            System.out.printf("Element found at %d",i+1);
    }
}