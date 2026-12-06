package com.hitms.lms;

/**
 * Factory that hides which concrete LibraryItem class has to be created.
 */
public final class LibraryItemFactory {

    private LibraryItemFactory() {
    }

    /**
     * Creates the LibraryItem subtype that matches the given type name.
     *
     * @param itemType "book", "dvd" or "magazine" (case-insensitive)
     * @param title    the title of the item
     * @param itemId   the unique item identifier
     * @return a new Book, DVD or Magazine
     * @throws IllegalArgumentException if itemType is not known
     */
    public static LibraryItem createLibraryItem(String itemType, String title, String itemId) {
        return switch (itemType.toLowerCase()) {
            case "book" -> new Book(title, itemId);
            case "dvd" -> new DVD(title, itemId);
            case "magazine" -> new Magazine(title, itemId);
            default -> throw new IllegalArgumentException("Unknown item type: " + itemType);
        };
    }
}
