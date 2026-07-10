package com.NaturalFoodOrder.model;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {

    // Stores cart items using menuId as the key
    private Map<Integer, CartItem> items;

    // Default Constructor
    public Cart() {
        items = new LinkedHashMap<>();
    }

    // Add item to cart
    public void addItem(CartItem item) {

        int menuId = item.getMenuId();

        if (items.containsKey(menuId)) {

            CartItem existingItem = items.get(menuId);

            existingItem.setQuantity(existingItem.getQuantity() + item.getQuantity());

        } else {

            items.put(menuId, item);
        }
    }

    // Update quantity
    public void updateItem(int menuId, int quantity) {

        if (items.containsKey(menuId)) {

            if (quantity <= 0) {

                items.remove(menuId);

            } else {

                items.get(menuId).setQuantity(quantity);
            }
        }
    }

    // Remove item
    public void removeItem(int menuId) {

        items.remove(menuId);
    }

    // Get all cart items
    public Collection<CartItem> getItems() {

        return items.values();
    }

    // Get total price
    public double getTotalPrice() {

        double total = 0;

        for (CartItem item : items.values()) {

            total += item.getTotalPrice();
        }

        return total;
    }

    // Check if cart is empty
    public boolean isEmpty() {

        return items.isEmpty();
    }

    // Clear the cart
    public void clearCart() {

        items.clear();
    }
}