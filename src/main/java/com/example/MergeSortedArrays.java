package com.example;

import java.util.Arrays;

public class MergeSortedArrays {
    public static int[] merge(int[] a, int[] b){

        //if either input array is null the merging is stopped
        if(a == null || b == null){
            throw new IllegalArgumentException("input array is null");

        }

        //outcome array, from both input arrays, holds all elements from input arrays

        int[] outcome = new int[a.length + b.length];


        //pointers

        int i = 0; //index for a
        int j = 0; //index for b
        int k = 0; //index for outcome array

        //loops through while both arrays still have elements left to compare 
        while(i < a.length && j < b.length){
            
            if(a[i] <= b[j]){
                outcome[k] = a[i]; //copy from array a
                i++; //pointer moves in a
            } else {
                outcome[k] = b[j]; //copy from b
                j++; //pointer in b moves
            }

            k++; //move to next pos. in outcome array
        }

        //if array has elements left, copy into outcome
        while(i < a.length){
            outcome[k] = a[i];
            i++;
            k++;
        }

        //if array b still has elements left, copy into outcome

        while(j < b.length){
            outcome[k] = b[j];
            j++;
            k++;
        }

        return outcome;

    }

    //main method, manual test

    public static void main(String[] args){
        int[] a = {0, 4, 6, 9};
        int[] b = {1, 2, 8, 11};
        System.out.println(Arrays.toString(merge(a, b)));
    }

 //Note: Do run java *right click* instead of runcode

}

