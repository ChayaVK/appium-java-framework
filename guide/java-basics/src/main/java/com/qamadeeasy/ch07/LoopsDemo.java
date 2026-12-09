package com.qamadeeasy.ch07;

public class LoopsDemo {

    public static void main(String[] args) {
        // #region for
        for (int i = 1; i <= 3; i++) {
            System.out.println("Running test number " + i);
        }
        // #endregion

        // #region while
        int attempts = 0;
        boolean screenReady = false;
        while (!screenReady) {
            attempts++;
            System.out.println("Checking the screen, attempt " + attempts);
            if (attempts == 3) {
                screenReady = true;    // pretend the screen is ready on the 3rd check
            }
        }
        System.out.println("Screen ready after " + attempts + " checks");
        // #endregion

        // #region dowhile
        int count = 10;
        do {
            System.out.println("do-while runs at least once, count = " + count);
            count++;
        } while (count < 5);
        // #endregion

        // #region foreach
        String[] devices = {"Pixel 6", "Galaxy S23", "iPhone 16"};
        for (String d : devices) {
            System.out.println("Run the suite on " + d);
        }
        // #endregion
    }
}
