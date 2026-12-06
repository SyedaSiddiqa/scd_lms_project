package com.hitms.lms;

import java.util.HashMap;
import java.util.Map;

/**
 * A single, shared in-memory "connection" to the library records (Singleton).
 */
public class LibraryDatabase {

    private static LibraryDatabase instance;

    /** Item id mapped to a short description of the item. */
    public final Map<String, String> records = new HashMap<>();

    private LibraryDatabase() { }

    /**
     * Returns the one and only database instance, creating it on first use.
     *
     * @return the shared LibraryDatabase
     */
    public static synchronized LibraryDatabase getInstance() {
        if (instance == null) {
            instance = new LibraryDatabase();
        }
        return instance;
    }
}
