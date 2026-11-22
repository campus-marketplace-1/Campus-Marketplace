package com.campusmarketplace;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FeatureToggleTest {

    @Test
    void testAIProductDescription() {
        assertDoesNotThrow(() ->
            FeatureToggle.isEnabled("aiProductDescription")
        );
    }

    @Test
    void testPersonalizedRecommendations() {
        assertDoesNotThrow(() ->
            FeatureToggle.isEnabled("personalizedRecommendations")
        );
    }

    @Test
    void testFeatureEnabled() {
        assertTrue(
            FeatureToggle.isFeatureVisible(true)
        );
    }

    @Test
    void testFeatureDisabled() {
        assertFalse(
            FeatureToggle.isFeatureVisible(false)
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
