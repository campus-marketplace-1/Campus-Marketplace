package com.campusmarketplace;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class RecommendationServiceTest {

    private final RecommendationService service =
        new RecommendationService();

    private final Item textbook = new Item(
        1, "Java Textbook", "Good condition.", 300, "student01"
    );

    private final Item notebook = new Item(
        2, "Notebook", "Useful for study.", 80, "student02"
    );

    private final Item calculator = new Item(
        3, "Calculator", "Scientific calculator for study.",
        250, "student03"
    );

    private final List<Item> items =
        List.of(textbook, notebook, calculator);

    @Test
    void recommendsMatchingItemsWhenEnabled() {
        assertEquals(
            List.of(notebook, calculator),
            service.recommend(items, "study", true)
        );
    }

    @Test
    void returnsEmptyListWhenDisabled() {
        assertTrue(
            service.recommend(items, "study", false).isEmpty()
        );
    }

    @Test
    void matchesTitleAndIgnoresCase() {
        assertEquals(
            List.of(textbook),
            service.recommend(items, "JAVA", true)
        );
    }

    @Test
    void returnsEmptyListWhenNoMatch() {
        assertTrue(
            service.recommend(items, "phone", true).isEmpty()
        );
    }

    @Test
    void handlesBlankKeyword() {
        assertTrue(
            service.recommend(items, " ", true).isEmpty()
        );
    }

    @Test
    void handlesNullKeyword() {
        assertTrue(
            service.recommend(items, null, true).isEmpty()
        );
    }

    @Test
    void handlesEmptyItemList() {
        assertTrue(
            service.recommend(List.of(), "study", true).isEmpty()
        );
    }
}