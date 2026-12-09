package com.qamadeeasy.ch07;

public class BreakContinue {

    public static void main(String[] args) {
        // #region break
        String[] products = {"Wireless Earbuds", "Smart Watch", "Fitness Band", "Webcam HD"};
        for (String p : products) {
            if (p.equals("Fitness Band")) {
                System.out.println("Found " + p + ", stop searching");
                break;                        // leave the loop now
            }
            System.out.println("Checked " + p);
        }
        // #endregion

        // #region continue
        int[] statusCodes = {200, 500, 200, 404, 200};
        for (int code : statusCodes) {
            if (code == 200) {
                continue;                     // skip the rest, go to the next one
            }
            System.out.println("Problem found: " + code);
        }
        // #endregion

        // #region nested
        String[] platforms = {"android", "ios"};
        String[] screens = {"Login", "Products"};
        for (String p : platforms) {
            for (String s : screens) {
                System.out.println(p + " checks the " + s + " screen");
            }
        }
        // #endregion
    }
}
