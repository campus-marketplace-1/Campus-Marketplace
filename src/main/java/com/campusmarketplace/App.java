package com.campusmarketplace;

import java.util.List;
import java.util.stream.Collectors;

public class App {

    public static void main(String[] args) {

        System.out.println("=== Campus Marketplace ===");

        // Sample marketplace items
        ItemService itemService = new ItemService();

        Item textbook = itemService.post(
            "Java Textbook", "Good condition.", 300, "student01"
        );

        itemService.post(
            "Notebook", "Useful for study.", 80, "student02"
        );

        itemService.post(
            "Calculator", "Scientific calculator for study.",
            250, "student03"
        );

        List<Item> items = itemService.browse();

        // Feature 1: AI Product Description
        AiDescriptionService aiService = new AiDescriptionService();

        boolean aiEnabled = FeatureToggle.isEnabled(
            "aiProductDescription"
        );

        if (aiEnabled) {
            System.out.println("[ON] AI Product Description");
            System.out.println(
                "AI-generated description: " +
                aiService.generate(textbook, aiEnabled)
            );
        } else {
            System.out.println("[OFF] AI Product Description");
            System.out.println(
                "Manual description: " +
                aiService.generate(textbook, aiEnabled)
            );
        }

        // Feature 2: Personalized Recommendations
        RecommendationService recommendationService =
            new RecommendationService();

        boolean recommendationsEnabled = FeatureToggle.isEnabled(
            "personalizedRecommendations"
        );

        if (recommendationsEnabled) {
            System.out.println("[ON] Personalized Recommendations");

            List<Item> recommended = recommendationService.recommend(
                items, "study", recommendationsEnabled
            );

            String names = recommended.stream()
                .map(Item::title)
                .collect(Collectors.joining(", "));

            System.out.println("Recommended: " + names);

        } else {
            System.out.println("[OFF] Personalized Recommendations");
        }

        // Role check demo (AccessControl)
        RoleDemo.run();
    }
}