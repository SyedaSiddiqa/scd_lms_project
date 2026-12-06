/** A printed book; may be borrowed for two weeks. */
public class Book extends LibraryItem {
    public Book(String title, String itemId) {
        super(title, itemId);
    }

    @Override
    public int getLoanPeriodDays() {
        return 14;
    }
}
