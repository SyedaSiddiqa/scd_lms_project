import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FineCalculatorTest {

    private final FineCalculator calculator = new FineCalculator();

    @Test
    void noFineBeforeGracePeriodEnds() {
        assertEquals(0.0, calculator.calculateFine(3));
    }

    @Test
    void noFineOnLastGraceDay() {
        assertEquals(0.0, calculator.calculateFine(5));
    }

    @Test
    void firstChargeableDayCostsHalfARupee() {
        assertEquals(0.5, calculator.calculateFine(6));
    }

    @Test
    void fineGrowsPerDay() {
        assertEquals(2.5, calculator.calculateFine(10));
    }

    @Test
    void fineIsCappedAtMaximum() {
        assertEquals(20.0, calculator.calculateFine(100));
    }

    @Test
    void negativeDaysGiveNoFine() {
        assertEquals(0.0, calculator.calculateFine(-2));
    }
}
