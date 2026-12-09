package com.qamadeeasy.ch20;

import java.util.ArrayList;
import java.util.List;

public class LambdaDemo {

    // #region fi
    interface Check {
        boolean test(int value);
    }
    // #endregion

    public static void main(String[] args) {
        // #region lambda
        Check isPositive = value -> value > 0;
        Check isCheap = value -> value < 1000;
        System.out.println(isPositive.test(499));    // true
        System.out.println(isCheap.test(2499));      // false
        // #endregion

        // #region foreach
        List<String> devices = List.of("Pixel 6", "Galaxy S23", "iPhone 16");
        devices.forEach(d -> System.out.println("Run on " + d));
        devices.forEach(System.out::println);        // method reference: same thing, shorter
        // #endregion

        // #region removeif
        List<Integer> prices = new ArrayList<>(List.of(2499, 0, 699, -5, 1499));
        prices.removeIf(p -> p <= 0);                 // drop bad values
        prices.sort((a, b) -> b - a);                 // high to low
        System.out.println(prices);
        // #endregion
    }
}
