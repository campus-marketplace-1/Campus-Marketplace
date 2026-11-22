package com.campusmarketplace;

public class App {

    public static void main(String[] args) {

        System.out.println("=== Campus Marketplace ===");

        // Feature 1: AI Product Description
        if (FeatureToggle.isEnabled("aiProductDescription")) {
            System.out.println(
                "[ON] AI Product Description"
            );
            System.out.println(
                "AI-generated description: " +
                "This textbook is in great condition."
            );
        } else {
            System.out.println(
                "[OFF] AI Product Description"
            );
        }

        // Feature 2: Personalized Recommendations
        if (FeatureToggle.isEnabled("personalizedRecommendations")) {
            System.out.println(
                "[ON] Personalized Recommendations"
            );
            System.out.println(
                "Recommended: Notebook, Calculator"
            );
        } else {
            System.out.println(
                "[OFF] Personalized Recommendations"
            );
        }
    }
}
