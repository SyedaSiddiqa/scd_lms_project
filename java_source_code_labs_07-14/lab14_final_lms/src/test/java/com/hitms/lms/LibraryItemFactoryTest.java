package com.hitms.lms;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LibraryItemFactoryTest {

    @Test
    void createsDvdWithSevenDayLoan() {
        LibraryItem item = LibraryItemFactory.createLibraryItem("dvd", "The Matrix", "D-014");
        assertInstanceOf(DVD.class, item);
        assertEquals(7, item.getLoanPeriodDays());
    }

    @Test
    void unknownTypeIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> LibraryItemFactory.createLibraryItem("vinyl", "Abbey Road", "V-001"));
    }
}
