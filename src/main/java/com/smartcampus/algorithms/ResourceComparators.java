package com.smartcampus.algorithms;

import com.smartcampus.model.Resource;
import java.util.Comparator;


 /*
 * <p><b>Owner:Yassine</b> Member 4.</p>
 */
public class ResourceComparators {

    private ResourceComparators() { }

    // Sorts the resources from the smallest capacity to the largest //
    public static Comparator<Resource> byCapacity() { return (a,b) -> Integer.compare(a.getCapacity(),b.getCapacity()); }

    // Sorts the resources with the most free slots first //
    public static Comparator<Resource> byAvailability() { return (a, b) -> Integer.compare(b.getAvailableSlots(), a.getAvailableSlots());} 
    // Sorts the resources that have been booked the most first //
    public static Comparator<Resource> byPopularity() { return (a, b) -> Integer.compare(b.getBookingCount(), a.getBookingCount()); }
}
