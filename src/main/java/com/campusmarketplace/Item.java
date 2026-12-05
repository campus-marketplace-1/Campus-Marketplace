package com.campusmarketplace;

/**
 * An item listed in the marketplace.
 * title and sellerId must not be blank; priceNtd must not be negative (0 means free).
 * A null description is stored as an empty string.
 */
public record Item(long id, String title, String description, int priceNtd, String sellerId) {
    public Item {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("title must not be blank");
        }
        if (priceNtd < 0) {
            throw new IllegalArgumentException("price must not be negative");
        }
        if (sellerId == null || sellerId.isBlank()) {
            throw new IllegalArgumentException("sellerId must not be blank");
        }
        if (description == null) {
            description = "";
        }
    }
}
