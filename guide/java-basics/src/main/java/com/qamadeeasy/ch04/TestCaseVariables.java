package com.qamadeeasy.ch04;

public class TestCaseVariables {

    public static void main(String[] args) {
        // #region declare
        String testName = "Login with valid user";   // text
        int stepCount = 5;                            // whole number
        double executionTime = 2.75;                  // number with decimals
        boolean passed = true;                        // true or false
        char priority = 'H';                          // one single character
        // #endregion

        System.out.println("Test: " + testName);
        System.out.println("Steps: " + stepCount);
        System.out.println("Time (s): " + executionTime);
        System.out.println("Passed: " + passed);
        System.out.println("Priority: " + priority);

        // #region change
        stepCount = 6;              // a variable can change
        System.out.println("Steps after update: " + stepCount);
        // #endregion
    }
}
