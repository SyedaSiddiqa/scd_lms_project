package com.hitms.lms;

/**
 * Calculates the fine for an overdue library item.
 *
 * <p>The first {@value #GRACE_PERIOD_DAYS} days are free, every later day
 * costs {@value #FINE_PER_DAY}, and the fine never exceeds
 * {@value #MAX_FINE}.</p>
 */
public class FineCalculator {

    private static final int GRACE_PERIOD_DAYS = 5;
    private static final double FINE_PER_DAY = 0.5;
    private static final double MAX_FINE = 20.0;

    /**
     * Returns the fine for an item that is overdue.
     *
     * @param daysOverdue number of days past the due date
     * @return the fine, between 0 and the maximum fine
     */
    public double calculateFine(int daysOverdue) {
        int chargeableDays = chargeableDays(daysOverdue);
        double fine = chargeableDays * FINE_PER_DAY;
        return capFine(fine);
    }

    private int chargeableDays(int daysOverdue) {
        return Math.max(0, daysOverdue - GRACE_PERIOD_DAYS);
    }

    private double capFine(double fine) {
        return Math.min(fine, MAX_FINE);
    }
}
