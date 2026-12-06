package com.hitms.lms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FineCalculatorTest {

    private final FineCalculator calculator = new FineCalculator();

    @Test
    void noFineInsideGracePeriod() {
        assertEquals(0.0, calculator.calculateFine(5));
    }

    @Test
    void fineGrowsPerDay() {
        assertEquals(2.5, calculator.calculateFine(10));
    }

    @Test
    void fineIsCappedAtMaximum() {
        assertEquals(20.0, calculator.calculateFine(100));
    }
}
