package com.campusmarketplace;

public class App {

    public static void main(String[] args) {

        System.out.println("=== Campus Marketplace ===");

        // Feature 1: AI Product Description
        boolean aiEnabled = FeatureToggle.isEnabled(
            "aiProductDescription"
        );

        if (FeatureToggle.isFeatureVisible(aiEnabled)) {
            System.out.println("[ON] AI Product Description");
            System.out.println(
                "AI-generated description: " +
                "This textbook is in great condition."
            );
        } else {
            System.out.println("[OFF] AI Product Description");
        }

        // Feature 2: Personalized Recommendations
        boolean recommendationsEnabled = FeatureToggle.isEnabled(
            "personalizedRecommendations"
        );

        if (FeatureToggle.isFeatureVisible(recommendationsEnabled)) {
            System.out.println("[ON] Personalized Recommendations");
            System.out.println(
                "Recommended: Notebook, Calculator"
            );
        } else {
            System.out.println("[OFF] Personalized Recommendations");
        }
        // Role check demo (AccessControl)
        RoleDemo.run();
    }
}
