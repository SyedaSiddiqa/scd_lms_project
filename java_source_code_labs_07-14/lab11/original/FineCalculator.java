public class FineCalculator {

    public double calculateFine(int daysOverdue) {
        if (daysOverdue <= 5) {
            return 0;
        }
        double fine = (daysOverdue - 5) * 0.5;
        if (fine > 20) {
            fine = 20;
        }
        return fine;
    }
}
