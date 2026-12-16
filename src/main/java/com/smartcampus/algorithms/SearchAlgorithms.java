package com.smartcampus.algorithms;

import com.smartcampus.structures.DynamicArray;
import java.util.Comparator;
import java.util.function.Predicate;

 /**  <p><b>Owner:Yassine</b> Member 4.</p>*/

public class SearchAlgorithms {

    private SearchAlgorithms() { }

// Returns every element that satisfies the condition in the original order. //
public static <T> DynamicArray<T> linearSearch(DynamicArray<T> data, Predicate<T> condition) {
    DynamicArray<T> matches = new DynamicArray<>();
    for (int i = 0; i < data.size(); i++) {
        if (condition.test(data.get(i))) {
            matches.add(data.get(i));
        }
    }
    return matches;
}

  //The list must already be sorted before calling the binary search method !//
  // returns the index of the item we are looking for or -1 if it doesnt exist //

public static <T> int binarySearch(DynamicArray<T> sortedData, T key, Comparator<? super T> comparator) {
    int left = 0, right = sortedData.size() - 1;
    while (left <= right) {
        int mid = left + (right - left) / 2;
        int result = comparator.compare(sortedData.get(mid), key);
        if (result == 0) return mid;
        else if (result < 0) left = mid + 1;
        else right = mid - 1;
    }
    return -1;
}
}
