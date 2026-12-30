package com.koda.questthree;

public class Product {
    private Long id;
    private String name;
    private long price;

    public Product(long id, String name, long price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public long getPrice() {
        return this.price;
    }

}
