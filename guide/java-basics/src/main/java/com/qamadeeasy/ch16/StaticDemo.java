package com.qamadeeasy.ch16;

public class StaticDemo {

    // #region counter
    static class TestRun {
        static int totalRuns = 0;    // ONE copy, shared by all objects
        String name;                 // each object has its own copy

        TestRun(String name) {
            this.name = name;
            totalRuns++;
        }
    }
    // #endregion

    // #region util
    static class StringUtils {
        static String onlyDigits(String text) {     // no object needed to call it
            return text.replaceAll("[^0-9]", "");
        }
    }
    // #endregion

    public static void main(String[] args) {
        // #region use
        new TestRun("Login");
        new TestRun("Search");
        TestRun third = new TestRun("Checkout");
        System.out.println(third.name + " is run number " + TestRun.totalRuns);
        System.out.println(StringUtils.onlyDigits("Cart (3 items)"));
        System.out.println(Math.max(4, 9));            // Math methods are static too
        // #endregion
    }
}
