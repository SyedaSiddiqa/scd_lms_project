package com.hitms.lms;

/**
 * A printed book that may be borrowed for 14 days.
 */
public class Book extends LibraryItem {

    /**
     * Creates a book.
     *
     * @param title  the title of the book
     * @param itemId the unique item identifier
     */
    public Book(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Returns the loan period of a book.
     *
     * @return 14 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 14;
    }
}
