package com.campusmarketplace;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class AppFeatureTest {

    @Test
    void testAppOutputMatchesFeatureFlags() {

        PrintStream originalOut = System.out;
        ByteArrayOutputStream output =
            new ByteArrayOutputStream();

        try {
            System.setOut(new PrintStream(
                output, true, StandardCharsets.UTF_8
            ));

            App.main(new String[0]);

        } finally {
            System.setOut(originalOut);
        }

        String result = output.toString(
            StandardCharsets.UTF_8
        );

        boolean aiEnabled = FeatureToggle.isEnabled(
            "aiProductDescription"
        );

        boolean recommendationsEnabled = FeatureToggle.isEnabled(
            "personalizedRecommendations"
        );

        if (aiEnabled) {
            assertTrue(result.contains(
                "[ON] AI Product Description"
            ));
            assertTrue(result.contains(
                "AI-generated description:"
            ));
        } else {
            assertTrue(result.contains(
                "[OFF] AI Product Description"
            ));
            assertFalse(result.contains(
                "AI-generated description:"
            ));
        }

        if (recommendationsEnabled) {
            assertTrue(result.contains(
                "[ON] Personalized Recommendations"
            ));
            assertTrue(result.contains(
                "Recommended: Notebook, Calculator"
            ));
        } else {
            assertTrue(result.contains(
                "[OFF] Personalized Recommendations"
            ));
            assertFalse(result.contains(
                "Recommended: Notebook, Calculator"
            ));
        }
    }
}
