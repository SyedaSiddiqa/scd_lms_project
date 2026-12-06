/** A DVD; may be borrowed for one week. */
public class DVD extends LibraryItem {
    public DVD(String title, String itemId) {
        super(title, itemId);
    }

    @Override
    public int getLoanPeriodDays() {
        return 7;
    }
}
