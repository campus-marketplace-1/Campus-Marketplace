package com.campusmarketplace;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FeatureToggleTest {

    @Test
    void testAIProductDescriptionEnabled() {
        assertTrue(
            FeatureToggle.isEnabled("aiProductDescription")
        );
    }

    @Test
    void testPersonalizedRecommendationsDisabled() {
        assertFalse(
            FeatureToggle.isEnabled("personalizedRecommendations")
        );
    }

    @Test
    void testUnknownFeature() {
        assertThrows(
            IllegalArgumentException.class,
            () -> FeatureToggle.isEnabled("unknownFeature")
        );
    }
}
