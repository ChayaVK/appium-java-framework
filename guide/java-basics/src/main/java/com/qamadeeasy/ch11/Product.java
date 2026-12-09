package com.qamadeeasy.ch11;

// #region class
public class Product {

    // fields: what every product HAS
    String name;
    double price;
    int stock;

    // constructor: how a new product is BUILT
    Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    // methods: what every product can DO
    boolean isInStock() {
        return stock > 0;
    }

    void printDetails() {
        System.out.println(name + " | Rs." + price + " | stock " + stock);
    }
}
// #endregion
