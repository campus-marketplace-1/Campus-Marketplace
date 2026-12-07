package com.campusmarketplace;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class AiDescriptionServiceTest {

    private final AiDescriptionService service =
        new AiDescriptionService();

    private final Item item = new Item(
        1, "Java Textbook", "Good condition.", 300, "student01"
    );

    @Test
    void generatesDescriptionWhenEnabled() {
        assertEquals(
            "Java Textbook is available for NT$300. Good condition.",
            service.generate(item, true)
        );
    }

    @Test
    void preservesManualDescriptionWhenDisabled() {
        assertEquals(
            "Good condition.",
            service.generate(item, false)
        );
    }

    @Test
    void handlesEmptyDescription() {
        Item empty = new Item(
            2, "Notebook", "", 80, "student02"
        );

        assertEquals(
            "Notebook is available for NT$80.",
            service.generate(empty, true)
        );
    }
}