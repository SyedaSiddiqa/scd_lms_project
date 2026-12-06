package com.hitms.lms;

/**
 * A DVD that may be borrowed for 7 days.
 */
public class DVD extends LibraryItem {

    /**
     * Creates a DVD.
     *
     * @param title  the title of the DVD
     * @param itemId the unique item identifier
     */
    public DVD(String title, String itemId) {
        super(title, itemId);
    }

    /**
     * Returns the loan period of a DVD.
     *
     * @return 7 days
     */
    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}
