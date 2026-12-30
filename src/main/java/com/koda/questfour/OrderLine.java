package com.koda.questfour;

public class OrderLine {
    public long productId;
    public long quantity;

    public OrderLine(long productId, long quantity) {
        if (quantity < 0) {
            throw new IllegalArgumentException("quantity cannot be negative");
        }

        this.productId = productId;
        this.quantity = quantity;

    }
}
