/** A magazine; may be borrowed for three days. */
public class Magazine extends LibraryItem {
    public Magazine(String title, String itemId) {
        super(title, itemId);
    }

    @Override
    public int getLoanPeriodDays() {
        return 3;
    }
}
