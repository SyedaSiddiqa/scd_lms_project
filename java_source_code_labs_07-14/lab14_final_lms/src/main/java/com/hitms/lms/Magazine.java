package com.hitms.lms;

/**
 * A magazine that may be borrowed for 3 days.
 */
public class Magazine extends LibraryItem {

    /**
     * Creates a magazine.
     *
     * @param title  the title of the magazine
     * @param itemId the unique item identifier
     */
    public Magazine(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Returns the loan period of a magazine.
     *
     * @return 3 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 3;
    }
}
