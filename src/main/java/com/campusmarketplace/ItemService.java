package com.campusmarketplace;

import java.util.ArrayList;
import java.util.List;

public class ItemService {

    private final List<Item> items = new ArrayList<>();
    private long nextId = 1;

    /** Lists a new item and returns it with its generated id. */
    public Item post(String title, String description, int priceNtd, String sellerId) {
    Item item = new Item(nextId, title, description, priceNtd, sellerId);
    nextId++;
    items.add(item);
    return item;
    }

    /** Returns a read-only snapshot of all listed items. */
    public List<Item> browse() {
        return List.copyOf(items);
    }
}
