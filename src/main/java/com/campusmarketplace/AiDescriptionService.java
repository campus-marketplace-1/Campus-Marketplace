package com.campusmarketplace;

public class AiDescriptionService {

    public String generate(Item item) {
        return generate(
            item,
            FeatureToggle.isEnabled("aiProductDescription")
        );
    }

    public String generate(Item item, boolean enabled) {

        if (!enabled) {
            return item.description();
        }

        return String.format(
            "%s is available for NT$%d. %s",
            item.title(),
            item.priceNtd(),
            item.description()
        ).trim();
    }
}