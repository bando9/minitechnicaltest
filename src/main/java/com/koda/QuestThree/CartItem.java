package com.koda.questthree;

public class CartItem {
    private Product product;
    private long quantity;

    public CartItem(Product product, long quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public long getQuantity() {
        return this.quantity;
    }

    public long subTotalPrice() {
        return this.product.getPrice() * quantity;
    }

    public long addQuantitty(long quantity) {
        return this.quantity += quantity;
    }

    public Product getProduct() {
        return this.product;
    }

    public String getName() {
        return this.product.getName();
    }

}
