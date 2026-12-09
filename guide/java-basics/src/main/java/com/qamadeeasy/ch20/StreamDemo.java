package com.qamadeeasy.ch20;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamDemo {

    record Product(String name, String category, double price) { }

    public static void main(String[] args) {
        // #region data
        List<Product> products = List.of(
                new Product("Wireless Earbuds", "Audio", 1499),
                new Product("Smart Watch", "Wearables", 3999),
                new Product("Bluetooth Speaker", "Audio", 2499),
                new Product("Phone Stand", "Accessories", 299),
                new Product("Webcam HD", "Computer", 2199)
        );
        // #endregion

        // #region filter
        List<String> audio = products.stream()
                .filter(p -> p.category().equals("Audio"))
                .map(Product::name)
                .collect(Collectors.toList());
        System.out.println("Audio: " + audio);
        // #endregion

        // #region checks
        boolean allPositive = products.stream().allMatch(p -> p.price() > 0);
        boolean anyWatch = products.stream().anyMatch(p -> p.category().equals("Wearables"));
        long under2000 = products.stream().filter(p -> p.price() < 2000).count();
        System.out.println(allPositive + " " + anyWatch + " " + under2000);
        // #endregion

        // #region numbers
        double total = products.stream().mapToDouble(Product::price).sum();
        List<Double> sortedPrices = products.stream().map(Product::price).sorted().toList();
        System.out.println("Total: " + total);
        System.out.println("Sorted: " + sortedPrices);
        // #endregion

        // #region first
        Optional<Product> pricey = products.stream().filter(p -> p.price() > 3000).findFirst();
        System.out.println(pricey.map(Product::name).orElse("none"));
        System.out.println(products.stream().map(Product::category).distinct().toList());
        // #endregion
    }
}
