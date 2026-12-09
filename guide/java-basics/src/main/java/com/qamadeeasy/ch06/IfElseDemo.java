package com.qamadeeasy.ch06;

public class IfElseDemo {

    public static void main(String[] args) {
        // #region if
        int batteryLevel = 15;
        if (batteryLevel < 20) {
            System.out.println("Battery low: charge the test phone");
        }
        // #endregion

        // #region ifelse
        String actualCount = "Showing 10 products";
        String expectedCount = "Showing 10 products";
        if (actualCount.equals(expectedCount)) {
            System.out.println("PASS: product count is correct");
        } else {
            System.out.println("FAIL: expected " + expectedCount + " but got " + actualCount);
        }
        // #endregion

        // #region ladder
        int appStartMs = 1800;
        if (appStartMs < 1000) {
            System.out.println("Fast");
        } else if (appStartMs < 3000) {
            System.out.println("Acceptable");
        } else {
            System.out.println("Too slow, raise a bug");
        }
        // #endregion

        // #region nested
        boolean isLoggedIn = true;
        String platform = "ios";
        if (isLoggedIn) {
            if (platform.equals("android")) {
                System.out.println("Close the keyboard with hideKeyboard()");
            } else {
                System.out.println("Close the keyboard with the Done key");
            }
        } else {
            System.out.println("Show the Login screen");
        }
        // #endregion
    }
}
