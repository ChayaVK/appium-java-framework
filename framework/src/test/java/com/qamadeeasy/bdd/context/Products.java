package com.qamadeeasy.bdd.context;

import java.util.Map;

/** The app's product names and their IDs, so feature files can use names. */
public final class Products {

    private static final Map<String, Integer> IDS = Map.of(
        "Wireless Earbuds", 1,
        "Smart Watch", 2,
        "Power Bank 10000 mAh", 3,
        "Phone Stand", 4,
        "Bluetooth Speaker", 5,
        "USB-C Cable", 6,
        "Fitness Band", 7,
        "Laptop Sleeve", 8,
        "Webcam HD", 9,
        "Wireless Mouse", 10
    );

    private Products() {}

    public static int idOf(String name) {
        Integer id = IDS.get(name);
        if (id == null) {
            throw new IllegalArgumentException("No product called '" + name + "'");
        }
        return id;
    }
}
