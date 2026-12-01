package LE6Q1;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Vector;

/*
Daniel Lin, Nov. 20/26
dlin243@uwo.ca
Program that checks the execution of various different sorting algorithms, with them all being manually implemented
with the use of for loops, and arrays etc.
 */
public class DanielTestingSortingMethods {
    public static void main(String[] args){
        //call header
        myHeader(6,1);

        //set size to 5
        int sz = 5;
        //should be 50000, but i'll keep it to 5 for now


        //create the two int arrays
        Integer[] arr = new Integer[sz];
        Integer[] backup = new Integer[sz];

        //create the array and put in random integers as requested by lab
        for(int i = 0; i < sz; i++){
            arr[i] = (int)(13 + Math.random() * 81);
        }

        //copy to backup so the unsorted array is the same everytime lol
        System.arraycopy(arr, 0, backup, 0, sz);

        //use a list so we can use the toString method (in instructions)
        List<Integer> list = Arrays.asList(arr);

        System.out.println("Testing execution time of different sorting methods for sorting " + sz + " random numbers:");

        //comment out the print statements if using 50000 (so ur terminal doesn't explode)
        //collections sort
        System.out.println("The unsorted list: " + list.toString());
        long startTime = System.nanoTime();
        Collections.sort(list);
        long elapsed = System.nanoTime() - startTime;
        System.out.printf("Collections' Sorting Time: %.2f milliseconds\n", elapsed/1e6);
        System.out.println("The sorted list using Collections' sort method: " + list.toString() + "\n");

        //selection sort
        System.arraycopy(backup, 0, arr, 0, sz);
        System.out.println("The unsorted list: " + list.toString());
        elapsed = selectionSort(arr);
        System.out.printf("Selection-Sort Time: %.2f milliseconds\n", elapsed/1e6);
        System.out.println("The sorted list using selection-sort: " + list.toString() + "\n");

        //bubble sort
        System.arraycopy(backup, 0, arr, 0, sz);
        System.out.println("The unsorted list: " + list.toString());
        elapsed = bubbleSort(arr);
        System.out.printf("Bubble-Sort Time: %.2f milliseconds\n", elapsed/1e6);
        System.out.println("The sorted list with Bubble-sort: " + list.toString() + "\n");

        //insertion sort
        System.arraycopy(backup, 0, arr, 0, sz);
        System.out.println("The unsorted list: " + list.toString());
        elapsed = insertionSort(arr);
        System.out.printf("Insertion-Sort Time: %.2f milliseconds\n", elapsed/1e6);
        System.out.println("The sorted list with Insertion-sort: " + list.toString() + "\n");

        //merge sort
        System.arraycopy(backup, 0, arr, 0, sz);
        System.out.println("The unsorted list: " + list.toString());
        elapsed = mergeSort(arr);
        System.out.printf("Merge-Sort Time: %.2f milliseconds\n", elapsed/1e6);
        System.out.println("The sorted list with Merge-sort: " + list.toString() + "\n");

        //quick sort
        System.arraycopy(backup, 0, arr, 0, sz);
        System.out.println("The unsorted list: " + list.toString());
        elapsed = quickSort(arr, 0, arr.length - 1);
        System.out.printf("Quick-Sort Time: %.2f milliseconds\n", elapsed/1e6);
        System.out.println("The sorted list with Quick-sort: " + list.toString() + "\n");

        //bucket sort
        System.arraycopy(backup, 0, arr, 0, sz);
        System.out.println("The unsorted list: " + list.toString());
        elapsed = bucketSort(arr, 0, arr.length - 1, 2);
        System.out.printf("Bucket-Sort Time: %.2f milliseconds\n", elapsed/1e6);
        System.out.println("The sorted list with Bucket-sort: " + list.toString() + "\n");

        //call footer
        myFooter(6,1);
    }

    //code taken from the pseudocode given in slides
    //method which takes in an array and sorts it using selection sort
    //selection method, splitting an array into a sorted left side and unsorted right side
    public static<T extends Comparable<? super T>> long selectionSort(T[] arr){
        long startTime = System.nanoTime();

        //iterate from outer index to inner index
        //provided code in slides stores indexes in variables, but not necessary,
        //so i'm going to write them using temporary variables only
        for(int i = 0; i < arr.length-1; i++){
            int min = i; //assume first value is smallest by default

            //iterate through array to find minimum
            for(int j = i+1; j < arr.length; j++){
                if(arr[j].compareTo(arr[min]) < 0){
                    min = j; //if smaller, then set min to new smallest
                }
            }
            //taken directly from slides, swap out the unsorted element
            //with the smallest element
            T temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
        return System.nanoTime()-startTime;
    }

    //code directly taken from the lectures
    //method which takes in an array and sorts it using bubblesort
    //bubblesort method with best case time complexity of O(n), compares pairs of elements
    public static<T extends Comparable<? super T>> long bubbleSort(T[] arr){
        long startTime = System.nanoTime();
        boolean pass = true;
        //iterate through arr
        for(int i = 1; i < arr.length && pass; i++){
            //upon one iteration stop further iterations unless a swap happens
            pass = false;
            //iterate a second time
            for(int j = 0; j < arr.length-i; j++){
                //swap them if element on left is greater
                if(arr[j].compareTo(arr[j+1]) > 0){
                    T temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                    //enable outside loop again
                    pass = true;
                }
            }
        }
        //return the time taken to run the bubblesort
        return System.nanoTime()-startTime;
    }

    //code taken from the pseudocode given in slides
    //method which takes in an array and sorts it using insertion sort
    //shifts elements to the right until the right spot is found
    public static<T extends Comparable<? super T>> long insertionSort(T[] arr){
        long startTime = System.nanoTime();

        //provided code in slides stores a lot of indexes in variables, but not necessary,
        //so i'm going to write them using mostly temporary variables again
        //start at one since element at index 0 is assumed sorted automatically
        for(int i = 1; i < arr.length; i++){
            T temp = arr[i];
            int j = 0; //declare outside so can be used after nested for-loop

            for(j = i-1; j >= 0 && arr[j].compareTo(temp) > 0; j--){
                //shift the elements over
                arr[j+1] = arr[j];
            }

            //place temporary variable in correct place
            arr[j+1] = temp;
        }
        return System.nanoTime()-startTime;
    }

    //all code is essentially given from the slides directly
    //method which takes in an array and sorts it using merge sort
    //makes use of the helper method (merge) defined in the slides
    public static<T extends Comparable<? super T>> long mergeSort(T[] arr){
        long startTime = System.nanoTime();

        //provided code AGAIN stores array length in a separate variable, i'm not gonna do that
        if (arr.length >= 2) { //check if the array has at least 2 elements
            int mid = arr.length/2;
            //first half
            T[] S1 = Arrays.copyOfRange(arr, 0, mid);
            //second half
            T[] S2 = Arrays.copyOfRange(arr, mid, arr.length);

            //use recursion!!
            mergeSort(S1);
            mergeSort(S2);

            //combine back together
            merge(S1, S2, arr);
        }
        return System.nanoTime()-startTime;
    }

    //helper method merge for mergesort (defined in the slides)
    //taken DIRECTLY from the slides word for word
    private static <T extends Comparable<? super T>> void merge(T[] S1, T[] S2, T[] S) {
        int i = 0;
        int j = 0; //declare pointers

        //compare elements, copy
        while (i+j < S.length) {
            if (j == S2.length || (i < S1.length && S1[i].compareTo(S2[j]) < 0)) {
                S[i+j] = S1[i++];
            } else {
                S[i+j] = S2[j++];
            }
        }
    }

    //again, quick-sort method taken from the psuedocode from slides
    //picks last element as pivot, split with left and right poitners
    public static<T extends Comparable<? super T>> long quickSort(T[] s, int a, int b){
        long startTime = System.nanoTime();

        if(a < b){
            T pivot = s[b]; //take last element as pivot
            int l = a; //left pointer
            int r = b - 1; //right pointer

            while(l <= r){
                //scan right until element larger than pivot
                while(l <= r && s[l].compareTo(pivot) <= 0){
                    l++;
                }
                //again, but scan left
                while(l <= r && s[r].compareTo(pivot) >= 0){
                    r--;
                }
                //swap if pointers dont cross
                if(l < r){
                    T temp = s[l];
                    s[l] = s[r];
                    s[r] = temp;
                    l++;
                    r--;
                }
            }
            //put pivot in its final spot
            T temp = s[l];
            s[l] = s[b];
            s[b] = temp;

            //recursive calls to sort both sides
            quickSort(s, a, l - 1);
            quickSort(s, l + 1, b);
        }
        return System.nanoTime()-startTime;
    }

    //bucket sort (or radix sort on slides) from lecture pseudocode USING VECTOR
    //sorts integers digit by digit by significance
    public static long bucketSort(Integer[] a, int first, int last, int maxDigits){
        long startTime = System.nanoTime();

        //create 10 buckets for digits 0-9
        Vector<Integer>[] buckets = new Vector[10];
        for(int i = 0; i < 10; i++){
            buckets[i] = new Vector<>();
        }

        int divisor = 1;
        for(int i = 0; i < maxDigits; i++){
            //clear all buckets before each pass
            for(int b = 0; b < 10; b++){
                buckets[b].clear();
            }

            //put each element into the matching digit bucket
            for(int index = first; index <= last; index++){
                int digit = (a[index] / divisor) % 10;
                buckets[digit].add(a[index]);
            }

            //copy buckets back into array a
            int arrIndex = first;
            for(int b = 0; b < 10; b++){
                for(int j = 0; j < buckets[b].size(); j++){
                    a[arrIndex++] = buckets[b].get(j);
                }
            }
            divisor *= 10; //move to next digit place
        }
        return System.nanoTime()-startTime;
    }

    //method that prints out the header information for the lab exercise
    //int n as an input displays the exercise number
    public static void myHeader(int n, int q){
        //lab exercise, prepared by, student no., then goal
        System.out.printf("Lab Exercise %d question %d", n, q);
        System.out.println("\nPrepared by: Daniel Lin");
        System.out.println("Student Number: 251482984");
        System.out.println("Goal of this Exercise: This exercise tests the various execution times of a number " +
                "\nof different sorting algorithsm which have all been manually defined" +
                "\n---------------------------\n");
    }

    //method that displays the footer information for lab exercise
    //int n displays the exercise number, which is displayed
    public static void myFooter(int n, int q){
        System.out.printf("-----------\n" +
                "Completion of lab exercise %d question %d was successful!", n, q);
        System.out.println("\nSigning off - Daniel");
    }
}