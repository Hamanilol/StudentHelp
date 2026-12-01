package com.smartcampus.model;

/**
 * The kinds of bookable resource named in the brief.
 *
 * <p><b>Why an enum:</b> the set is small and fixed, so an enum prevents typos and
 * gives the BST of categories a stable set of top-level keys.</p>
 */
public enum ResourceType {
    CLASSROOM,
    LAB,
    STUDY_ROOM
}
