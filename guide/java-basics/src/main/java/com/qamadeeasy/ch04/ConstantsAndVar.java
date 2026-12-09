package com.qamadeeasy.ch04;

public class ConstantsAndVar {

    public static void main(String[] args) {
        // #region final
        final String APPIUM_URL = "http://127.0.0.1:4723";
        final int TIMEOUT_SECONDS = 10;
        // APPIUM_URL = "http://other";   // not allowed: final cannot change
        // #endregion
        System.out.println(APPIUM_URL + " / timeout " + TIMEOUT_SECONDS);

        // #region var
        var platform = "android";   // Java works out that this is a String
        var retries = 2;            // ... and that this is an int
        // #endregion
        System.out.println(platform + " with " + retries + " retries");
    }
}
