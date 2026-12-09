package com.qamadeeasy.ch04;

public class Casting {

    public static void main(String[] args) {
        // #region widening
        int items = 3;
        double itemsAsDouble = items;          // small -> big: automatic
        System.out.println(itemsAsDouble);
        // #endregion

        // #region narrowing
        double price = 1299.99;
        int rupees = (int) price;              // big -> small: you must cast
        System.out.println(rupees);            // the decimals are cut off
        // #endregion

        // #region parse
        String countText = "42";               // text read from an app screen
        int count = Integer.parseInt(countText);
        double amount = Double.parseDouble("499.50");
        System.out.println(count + 1);
        System.out.println(amount * 2);
        String back = String.valueOf(count);   // number -> text
        System.out.println(back + 1);          // "42" + 1 joins text
        // #endregion
    }
}
