
package com.campusmarketplace;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class FeatureToggle {

    private static final Pattern FLAG_PATTERN =
        Pattern.compile("\"([^\"]+)\"\\s*:\\s*(true|false)");

    public static boolean isFeatureVisible(boolean enabled) {
        return enabled;
    }

    public static boolean isEnabled(String featureName) {
        try (InputStream input = FeatureToggle.class
                .getClassLoader()
                .getResourceAsStream("flags.json")) {

            if (input == null) {
                throw new IllegalStateException(
                    "flags.json not found"
                );
            }

            String json = new String(
                input.readAllBytes(),
                StandardCharsets.UTF_8
            );

            return parseFlag(json, featureName);

        } catch (IOException e) {
            throw new IllegalStateException(
                "Cannot read flags.json", e
            );
        }
    }

    static boolean parseFlag(String json, String featureName) {
        Matcher matcher = FLAG_PATTERN.matcher(json);

        while (matcher.find()) {
            if (matcher.group(1).equals(featureName)) {
                return Boolean.parseBoolean(matcher.group(2));
            }
        }

        throw new IllegalArgumentException(
            "Unknown or missing feature: " + featureName
        );
    }
}
