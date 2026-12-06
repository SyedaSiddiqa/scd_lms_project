package com.hitms.lms;

import java.util.ArrayList;
import java.util.List;

/**
 * A loan of one item to one member; notifies observers when it is overdue.
 */
public class Loan {

    private final LibraryItem item;
    private final String memberName;
    private final List<LoanObserver> observers = new ArrayList<>();

    /**
     * Creates a loan.
     *
     * @param item       the borrowed item
     * @param memberName the borrowing member
     */
    public Loan(LibraryItem item, String memberName) {
        this.item = item;
        this.memberName = memberName;
    }

    /**
     * Registers an observer for overdue notifications.
     *
     * @param observer the observer to add
     */
    public void addObserver(LoanObserver observer) {
        observers.add(observer);
    }

    /** Tells every registered observer that this loan is overdue. */
    public void notifyOverdue() {
        for (LoanObserver observer : observers) {
            observer.onOverdue(item, memberName);
        }
    }
}
