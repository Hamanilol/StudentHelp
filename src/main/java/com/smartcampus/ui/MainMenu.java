package com.smartcampus.ui;

/**
 * Top-level menu. Shows the five features and routes to the matching feature menu.
 *
 * <p><b>Design decision:</b> one small class per feature so each member edits only their own
 * file (no merge conflicts). Menus only read input and print output; all logic is in the services.</p>
 *
 * <p><b>Owner:</b> Member 1.</p>
 */
public class MainMenu {

    public MainMenu() {
        // TODO: receive the five feature menus
    }

    /** Runs this menu's input loop until the user chooses to go back. */
    public void run() { throw new UnsupportedOperationException("TODO"); }

    /** Prints the menu options. */
    private void showOptions() { throw new UnsupportedOperationException("TODO"); }

    /** Reads a validated integer from the console. */
    private int readInt(String prompt) { throw new UnsupportedOperationException("TODO"); }
}
