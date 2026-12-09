package com.qamadeeasy.ch10;

public class ScopeDemo {

    static int totalRuns = 0;          // visible to every method in this class

    static void runTest(String name) {
        int steps = 3;                 // only lives inside runTest
        totalRuns++;
        System.out.println(name + " ran " + steps + " steps");
    }

    public static void main(String[] args) {
        runTest("LoginTest");
        runTest("SearchTest");
        System.out.println("Total runs: " + totalRuns);
        // System.out.println(steps);  // error: steps is not visible here
    }
}
