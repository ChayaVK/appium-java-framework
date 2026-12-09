package com.qamadeeasy.ch17;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListDemo {

    public static void main(String[] args) {
        // #region create
        List<String> cart = new ArrayList<>();
        cart.add("Wireless Earbuds");
        cart.add("Phone Stand");
        cart.add("Webcam HD");
        cart.add("Wireless Earbuds");          // duplicates are allowed
        System.out.println(cart);
        System.out.println("Items: " + cart.size());
        // #endregion

        // #region read
        System.out.println("First: " + cart.get(0));
        System.out.println("Has webcam? " + cart.contains("Webcam HD"));
        System.out.println("Stand at index " + cart.indexOf("Phone Stand"));
        // #endregion

        // #region change
        cart.set(1, "Power Bank 10000 mAh"); // replace item 1
        cart.remove("Webcam HD");            // remove by value
        cart.remove(0);                      // remove by index
        System.out.println(cart);
        // #endregion

        // #region loop
        List<Integer> prices = new ArrayList<>(List.of(2499, 699, 1499, 199));
        for (int p : prices) {
            System.out.print(p + " ");
        }
        System.out.println();
        Collections.sort(prices);
        System.out.println("Sorted: " + prices);
        System.out.println("Max: " + Collections.max(prices) + ", Min: " + Collections.min(prices));
        // #endregion

        // #region sortcheck
        List<Integer> shown = List.of(199, 699, 1499, 2499);  // prices read from the app
        List<Integer> expected = new ArrayList<>(shown);
        Collections.sort(expected);
        System.out.println("Sorted low to high? " + shown.equals(expected));
        // #endregion
    }
}
