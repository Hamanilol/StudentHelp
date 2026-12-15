package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import java.util.Comparator;

public class MergeSort {

    private MergeSort() {
    }

    //Sorts the array using the comparator object //
    public static <T> void sort(DynamicArray<T> data, Comparator<? super T> comparator) {
        mergeSort(data, comparator, 0, data.size() - 1); //Calls the mergeSort method that is defined after this method
    }

// first splits the part in half then sorts both halves alone and then merges them // 
    private static <T> void mergeSort(DynamicArray<T> data,
            Comparator<? super T> comparator, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = (left + right) / 2;
        mergeSort(data, comparator, left, mid);   //Calls the mergeSort method forleft side so recursive call    
        mergeSort(data, comparator, mid + 1, right);   //Calls the mergeSort method for right side so recursive call
        merge(data, comparator, left, mid, right);     //Calls the merge method 
    }

// Takes two halves that are already sorted and combines them into one sorted part //
    private static <T> void merge(DynamicArray<T> data,
            Comparator<? super T> comparator, int left, int mid, int right) {
        DynamicArray<T> temp = new DynamicArray<>();
        int i = left, j = mid + 1;

        // compares the front item of each half and adds the smaller one to the temporary array//
        while (i <= mid && j <= right) {
            if (comparator.compare(data.get(i), data.get(j)) <= 0) {
                temp.add(data.get(i++));
            } else {
                temp.add(data.get(j++));
            }
        }

        while (i <= mid) {
            temp.add(data.get(i++));
        }
        while (j <= right) {
            temp.add(data.get(j++));
        }
        for (int t = 0; t < temp.size(); t++) {
            data.set(left + t, temp.get(t)); // copies the merged result that was done in the temporary  array back into the main data array
        }
    }
}
