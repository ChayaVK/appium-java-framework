package com.qamadeeasy.ch09;

public class StringMethods {

    public static void main(String[] args) {
        // #region basics
        String title = "Products | QAMadeEasy Shop";
        System.out.println(title.length());                  // 26
        System.out.println(title.toUpperCase());
        System.out.println(title.toLowerCase());
        System.out.println(title.charAt(0));                 // P
        System.out.println(title.contains("QAMadeEasy"));    // true
        System.out.println(title.startsWith("Products"));    // true
        System.out.println(title.endsWith("Shop"));          // true
        // #endregion

        // #region find
        System.out.println(title.indexOf("|"));              // 9
        System.out.println(title.substring(0, 8));           // Products
        System.out.println(title.substring(11));             // QAMadeEasy Shop
        // #endregion

        // #region clean
        String messy = "   Welcome back, Asha!   ";
        System.out.println("[" + messy.trim() + "]");
        System.out.println("[" + messy.strip() + "]");
        System.out.println("".isEmpty());                   // true
        System.out.println("   ".isBlank());                // true
        // #endregion

        // #region replace
        String price = "₹1,299.00";
        String digits = price.replace("₹", "").replace(",", "");
        System.out.println(digits);                          // 1299.00
        double value = Double.parseDouble(digits);
        System.out.println(value + 100);                     // 1399.0
        // #endregion

        // #region split
        String message = "Order #1005 placed on 07-12-2026";
        String[] words = message.split(" ");
        System.out.println(words.length);                    // 5
        System.out.println(words[1]);                        // #1005
        String orderId = words[1].replace("#", "");
        System.out.println(Integer.parseInt(orderId) + 1);   // 1006
        // #endregion

        // #region join
        String joined = String.join(", ", "Pixel 6", "Galaxy S23", "iPhone 16");
        System.out.println(joined);
        String line = String.format("%s finished in %.2f seconds", "LoginTest", 2.5);
        System.out.println(line);
        // #endregion
    }
}
