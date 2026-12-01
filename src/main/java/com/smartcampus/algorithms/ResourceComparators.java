package com.smartcampus.algorithms;

import com.smartcampus.model.Resource;
import java.util.Comparator;

/**
 * Ready-made comparators for sorting and binary-searching resources.
 *
 * <p><b>Design decision:</b> the sort and search algorithms are generic and know nothing about
 * resources. All "sort by X" knowledge lives here, so adding a new sort criterion never requires
 * touching an algorithm.</p>
 *
 * <p><b>Owner:</b> Member 4.</p>
 */
public class ResourceComparators {

    private ResourceComparators() { }

    /** Largest capacity first or smallest first, decided at implementation time. */
    public static Comparator<Resource> byCapacity() { throw new UnsupportedOperationException("TODO"); }

    /** Most available slots first. */
    public static Comparator<Resource> byAvailability() { throw new UnsupportedOperationException("TODO"); }

    /** Most frequently booked first. */
    public static Comparator<Resource> byPopularity() { throw new UnsupportedOperationException("TODO"); }
}
