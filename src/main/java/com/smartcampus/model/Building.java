package com.smartcampus.model;

/**
 * A campus building. Each building becomes one <b>vertex</b> of the campus graph.
 *
 * <p><b>Design decision:</b> the graph itself stores only the building id (a String).
 * Full details live here and are looked up through a hash table, so the graph stays small
 * and generic.</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class Building {

    private String id;
    private String name;
    private String description;

    public Building(String id, String name, String description) {
        // TODO: assign fields
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Building id must not be empty");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Building name must not be empty");
        }
        this.id = id;
        this.name = name;
        if (description == null) {
            this.description = "";
        } else {
            this.description = description;
        }
    }

    public String getId() { throw new UnsupportedOperationException("TODO"); }

    public String getName() { throw new UnsupportedOperationException("TODO"); }

    public String getDescription() { throw new UnsupportedOperationException("TODO"); }

    @Override
    public String toString() { throw new UnsupportedOperationException("TODO"); }
}
