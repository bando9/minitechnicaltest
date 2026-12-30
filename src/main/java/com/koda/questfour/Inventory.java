package com.koda.questfour;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
    private Map<Integer, Integer> stock;

    public Inventory(Map<Integer, Integer> initialStock) {
        this.stock = (initialStock != null) ? new HashMap<>(initialStock) : new HashMap<>();
    }

    public boolean processOrder(List<OrderLine> items) {
        if (items == null || items.isEmpty()) {
            return false;
        }

        Map<Integer, Integer> totalNeeded = new HashMap<>();
        for (OrderLine item : items) {
            if (item == null || item.quantity <= 0) {
                return false;
            }
            int productId = (int) item.productId;
            int qty = (int) item.quantity;
            totalNeeded.put(productId, totalNeeded.getOrDefault(productId, 0) + qty);
        }

        for (Map.Entry<Integer, Integer> entry : totalNeeded.entrySet()) {
            int productId = entry.getKey();
            int needed = entry.getValue();

            if (!stock.containsKey(productId) || stock.get(productId) < needed) {
                return false;
            }
        }

        for (Map.Entry<Integer, Integer> entry : totalNeeded.entrySet()) {
            int productId = entry.getKey();
            int needed = entry.getValue();
            stock.put(productId, stock.get(productId) - needed);
        }

        return true;
    }

    public int getStock(int productId) {
        return stock.getOrDefault(productId, 0);
    }
}
