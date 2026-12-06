package com.hitms.lms;

/**
 * Checked exception thrown when a requested book has no copies left.
 */
public class BookUnavailableException extends Exception {

    /**
     * Creates the exception with a clear message.
     *
     * @param message describes which book is unavailable
     */
    public BookUnavailableException(String message) {
        super(message);
    }
}
