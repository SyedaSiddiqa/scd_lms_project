package com.hitms.lms;

/**
 * Receives a notification when a loan becomes overdue (Observer).
 */
@FunctionalInterface
public interface LoanObserver {

    /**
     * Called by a Loan when its due date has passed.
     *
     * @param item       the overdue item
     * @param memberName the member who borrowed it
     */
    void onOverdue(LibraryItem item, String memberName);
}
