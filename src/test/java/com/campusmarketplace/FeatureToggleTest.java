package com.campusmarketplace;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FeatureToggleTest {

    @Test
    void testAIProductDescription() {
        assertDoesNotThrow(() -> {
            FeatureToggle.isEnabled("aiProductDescription");
        });
    }

    @Test
    void testPersonalizedRecommendations() {
        assertDoesNotThrow(() -> {
            FeatureToggle.isEnabled("personalizedRecommendations");
        });
    }

    @Test
    void testUnknownFeature() {
        assertThrows(
            IllegalArgumentException.class,
            () -> FeatureToggle.isEnabled("unknownFeature")
        );
    }
}
