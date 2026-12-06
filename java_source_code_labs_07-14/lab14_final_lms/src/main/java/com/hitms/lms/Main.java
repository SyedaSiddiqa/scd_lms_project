package com.hitms.lms;

/**
 * Demonstration driver for the Library Management System.
 */
public class Main {

    private static final int DAYS_OVERDUE = 10;

    /**
     * Runs the demo: add, issue, return, factory, singleton and overdue alert.
     *
     * @param args command line arguments (unused)
     */
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        LibraryDatabase database = LibraryDatabase.getInstance();
        FineCalculator fines = new FineCalculator();

        System.out.println("=== Library Management System demo ===");
        System.out.println("Added 'Clean Code': copies = " + service.addBook("Clean Code", 3));

        try {
            System.out.println("Issued 'Clean Code': copies left = " + service.issueBook("Clean Code"));
            System.out.println("Returned 'Clean Code': copies now = " + service.returnBook("Clean Code"));
            service.issueBook("Never Added");
        } catch (BookUnavailableException e) {
            System.out.println("Issue failed: " + e.getMessage());
        }

        LibraryItem dvd = LibraryItemFactory.createLibraryItem("dvd", "The Matrix", "D-014");
        database.records.put("D-014", dvd.toString());
        System.out.println("Factory created " + dvd.getClass().getSimpleName() + ": " + dvd
                + " -> loan period " + dvd.getLoanPeriodDays() + " days");
        System.out.println("Database holds: " + database.records);

        Loan loan = new Loan(dvd, "Aisha Khan");
        loan.addObserver((item, member) -> System.out.println("[EMAIL] " + member
                + ", please return '" + item + "' -- it is overdue. Fine so far: Rs. "
                + fines.calculateFine(DAYS_OVERDUE) + " (" + DAYS_OVERDUE + " days overdue)"));
        loan.notifyOverdue();
    }
}
