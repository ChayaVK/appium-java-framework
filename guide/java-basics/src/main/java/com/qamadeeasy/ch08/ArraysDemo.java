package com.qamadeeasy.ch08;

import java.util.Arrays;

public class ArraysDemo {

    public static void main(String[] args) {
        // #region create
        String[] devices = {"Pixel 6", "Galaxy S23", "iPhone 16"};
        int[] prices = new int[4];          // 4 empty boxes, each starts at 0
        prices[0] = 1499;
        prices[1] = 3999;
        prices[2] = 299;
        prices[3] = 2499;
        // #endregion

        // #region read
        System.out.println("First device: " + devices[0]);
        System.out.println("Last device: " + devices[devices.length - 1]);
        System.out.println("How many prices: " + prices.length);
        // #endregion

        // #region loop
        int total = 0;
        for (int i = 0; i < prices.length; i++) {
            total += prices[i];
        }
        System.out.println("Total: " + total);
        // #endregion

        // #region helpers
        System.out.println(Arrays.toString(prices));   // print the whole array
        Arrays.sort(prices);                            // sort low -> high
        System.out.println(Arrays.toString(prices));
        System.out.println("Cheapest: " + prices[0]);
        // #endregion
    }
}
