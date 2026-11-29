
package com.campusmarketplace;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class FeatureToggleTest {

    @ParameterizedTest
    @CsvSource({
        "true, true",
        "true, false",
        "false, true",
        "false, false"
    })
    void testFeatureCombinations(
            boolean aiEnabled,
            boolean recommendationEnabled) {

        String json = """
            {
                "aiProductDescription": %s,
                "personalizedRecommendations": %s
            }
            """.formatted(aiEnabled, recommendationEnabled);

        assertEquals(
            aiEnabled,
            FeatureToggle.parseFlag(json, "aiProductDescription")
        );

        assertEquals(
            recommendationEnabled,
            FeatureToggle.parseFlag(json, "personalizedRecommendations")
        );
    }

    @Test
    void testCustomFeature() {
        String json = """
            {"newFeature": true}
            """;

        assertTrue(
            FeatureToggle.parseFlag(json, "newFeature")
        );
    }

    @Test
    void testUnknownFeature() {
        String json = """
            {"aiProductDescription": true}
            """;

        assertThrows(
            IllegalArgumentException.class,
            () -> FeatureToggle.parseFlag(json, "unknownFeature")
        );
    }

    @Test
    void testMissingFlags() {
        assertThrows(
            IllegalArgumentException.class,
            () -> FeatureToggle.parseFlag("{}", "aiProductDescription")
        );
    }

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
        assertTrue(FeatureToggle.isFeatureVisible(true));
    }

    @Test
    void testFeatureDisabled() {
        assertFalse(FeatureToggle.isFeatureVisible(false));
    }
}
