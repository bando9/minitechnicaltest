package com.koda.questthree;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private final Map<Long, CartItem> items = new HashMap<>();

    public boolean addItem(Product product, int quantity) {
        Long productId = product.getId();

        if (quantity < 0) {
            return false;
        }

        if (items.containsKey(productId)) {
            items.get(productId).addQuantitty(quantity);
            return true;
        } else {
            items.put(productId, new CartItem(product, quantity));
            return true;

        }

    }

    public boolean removeItem(long productId) {
        return items.remove(productId) != null;
    }

    public long getTotalPrice() {
        long totalPrice = 0;

        for (CartItem item : items.values()) {
            totalPrice += item.subTotalPrice();
        }

        return totalPrice;
    }

    public void getItem() {
        for (CartItem item : items.values()) {
            System.out.println(item.getName());
            System.out.println(item.getQuantity());
        }
    }

}
