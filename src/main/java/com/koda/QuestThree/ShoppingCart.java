package com.koda.questthree;

import java.util.HashMap;
import java.util.Map;

public class ShoppingCart {
    private final Map<Long, CartItem> items = new HashMap<>();

    public boolean addItem(Product product, int quantity) {

        CartItem existProduct = items.get(product);

        if (product.getId() == existProduct.getProduct().getId()) {
            existProduct.addQuantitty(quantity);
        }

        items.put(product.getId(), new CartItem(product, quantity));

        // if (product.id == items.proud)

        // items.add(product);

        // boolean isExistsProduct = items.getProduct().getId() == product.getId();
        // long productQuantity = items.getQuantity();

        // if (quantity < 0) {
        // return false;
        // }

        // if (isExistsProduct) {
        // productQuantity += quantity;
        // return true;
        // } else if (!isExistsProduct) {
        // items.setQuantity(quantity);
        // return true;
        // }

        // List<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(20);
        // list.get(0); // ambil elemen indeks 0
        // list.set(0, 99); // ubah elemen indeks 0
        // list.remove(list.size() - 1); // hapus elemen terakhir (O(1))
        // list.isEmpty();

        // Map<String, Integer> map = new HashMap<>();
        // map.put("apple", 3);
        // map.get("apple");
        // map.getOrDefault("banana", 0); // cegah NullPointerException
        // map.containsKey("apple");
        // map.remove("apple");

        return false;

    }

    public boolean removeItem(Long productId) {
        items.remove(productId);
        return false;

        // boolean isExistsProduct = items.getProduct().getId() == productId;

        // if (!isExistsProduct) {
        // return false;
        // } else {
        // items.setQuantity(0);
        // return true;
        // }

    }

    public long getTotalPrice() {
        long totalPrice = 0;

        for (Long i = 0L; i <= items.size(); i++) {
            var item = items.get(i);
            totalPrice += item.subTotalPrice();
        }

        return totalPrice;
    }

}
