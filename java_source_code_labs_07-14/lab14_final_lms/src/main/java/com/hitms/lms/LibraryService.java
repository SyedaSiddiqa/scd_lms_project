package com.hitms.lms;

import java.util.HashMap;
import java.util.Map;

/**
 * Keeps track of how many copies of each book the library holds and
 * handles adding, issuing and returning books.
 */
public class LibraryService {

    /** Catalogue: book title mapped to the copies currently available. */
    private final Map<String, Integer> catalogue = new HashMap<>();

    /** Creates an empty library service with no books in the catalogue. */
    public LibraryService() {
    }

    /**
     * Adds copies of a book to the catalogue.
     *
     * @param title  the title of the book
     * @param copies how many copies to add (must not be negative)
     * @return the total number of copies available after adding
     * @throws IllegalArgumentException if copies is negative
     */
    public int addBook(String title, int copies) {
        if (copies < 0) {
            throw new IllegalArgumentException("Copies cannot be negative.");
        }
        catalogue.merge(title, copies, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Issues one copy of the given title from the catalogue.
     *
     * @param title the title of the book to issue
     * @return the number of copies remaining after the issue
     * @throws BookUnavailableException if no copies of title are available
     */
    public int issueBook(String title) throws BookUnavailableException {
        if (catalogue.getOrDefault(title, 0) <= 0) {
            throw new BookUnavailableException("'" + title + "' has no copies available.");
        }
        catalogue.merge(title, -1, Integer::sum);
        return catalogue.get(title);
    }

    /**
     * Returns one copy of the given title to the catalogue.
     *
     * @param title the title of the book being returned
     * @return the number of copies available after the return
     */
    public int returnBook(String title) {
        catalogue.merge(title, 1, Integer::sum);
        return catalogue.get(title);
    }
}
