package com.campusmarketplace;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ItemServiceTest {

    @Test
    void postedItemAppearsInBrowse() {
        ItemService service = new ItemService();
        Item item = service.post("Calculus textbook", "Good condition", 300, "s001");
        assertEquals(1, service.browse().size());
        assertEquals(item, service.browse().get(0));
    }

    @Test
    void idsAreUnique() {
        ItemService service = new ItemService();
        Item a = service.post("Desk lamp", "", 150, "s001");
        Item b = service.post("Bike", "", 1200, "s002");
        assertNotEquals(a.id(), b.id());
    }

    @Test
    void blankTitleIsRejected() {
        ItemService service = new ItemService();
        assertThrows(IllegalArgumentException.class,
                () -> service.post(" ", "desc", 100, "s001"));
    }

    @Test
    void negativePriceIsRejected() {
        ItemService service = new ItemService();
        assertThrows(IllegalArgumentException.class,
                () -> service.post("Lamp", "desc", -1, "s001"));
    }

    @Test
    void browseResultCannotBeModified() {
        ItemService service = new ItemService();
        service.post("Lamp", "", 100, "s001");
        assertThrows(UnsupportedOperationException.class,
                () -> service.browse().clear());
    }

    @Test
    void blankSellerIdIsRejected() {
        ItemService service = new ItemService();
        assertThrows(IllegalArgumentException.class,
                () -> service.post("Lamp", "desc", 100, " "));
    }
    
    @Test
    void zeroPriceIsAllowedForFreeItems() {
        ItemService service = new ItemService();
        assertEquals(0, service.post("Free books", "", 0, "s001").priceNtd());
    }
    
    @Test
    void nullDescriptionIsStoredAsEmpty() {
        ItemService service = new ItemService();
        assertEquals("", service.post("Lamp", null, 100, "s001").description());
    }
    
    @Test
    void rejectedPostDoesNotConsumeAnId() {
        ItemService service = new ItemService();
        assertThrows(IllegalArgumentException.class,
                () -> service.post(" ", "desc", 100, "s001"));
        assertEquals(1, service.post("Lamp", "desc", 100, "s001").id());
    }
}
