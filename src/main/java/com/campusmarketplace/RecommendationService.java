package com.campusmarketplace;

import java.util.List;
import java.util.Locale;

public class RecommendationService {

    public List<Item> recommend(
            List<Item> items, String keyword) {

        return recommend(
            items,
            keyword,
            FeatureToggle.isEnabled("personalizedRecommendations")
        );
    }

    public List<Item> recommend(
            List<Item> items,
            String keyword,
            boolean enabled) {

        if (!enabled || keyword == null || keyword.isBlank()) {
            return List.of();
        }

        String query = keyword.trim().toLowerCase(Locale.ROOT);

        return items.stream()
            .filter(item ->
                item.title().toLowerCase(Locale.ROOT).contains(query)
                || item.description().toLowerCase(Locale.ROOT).contains(query)
            )
            .toList();
    }
}