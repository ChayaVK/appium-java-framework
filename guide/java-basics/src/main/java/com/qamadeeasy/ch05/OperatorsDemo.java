package com.qamadeeasy.ch05;

public class OperatorsDemo {

    public static void main(String[] args) {
        // #region arithmetic
        int total = 10, passed = 7;
        System.out.println("Failed: " + (total - passed));      // 3
        System.out.println("Sum: " + (total + passed));         // 17
        System.out.println("Product: " + (total * 2));          // 20
        System.out.println("Divide: " + (passed / 2));          // 3, not 3.5!
        System.out.println("Divide: " + (passed / 2.0));        // 3.5
        System.out.println("Remainder: " + (passed % 2));       // 1
        double passRate = passed * 100.0 / total;
        System.out.println("Pass rate: " + passRate + "%");
        // #endregion

        // #region compare
        int expected = 5, actual = 5;
        System.out.println(actual == expected);   // true
        System.out.println(actual != expected);   // false
        System.out.println(actual > 3);           // true
        System.out.println(actual <= 4);          // false
        // #endregion

        // #region logical
        boolean isDisplayed = true, isEnabled = false;
        System.out.println(isDisplayed && isEnabled);   // AND: both must be true -> false
        System.out.println(isDisplayed || isEnabled);   // OR: one is enough   -> true
        System.out.println(!isEnabled);                 // NOT: flips it       -> true
        // #endregion

        // #region assign
        int retries = 0;
        retries++;            // retries = retries + 1
        retries += 2;         // retries = retries + 2
        System.out.println("Retries: " + retries);   // 3
        int left = 10;
        left--;               // left = left - 1
        left *= 2;            // left = left * 2
        System.out.println("Left: " + left);         // 18
        // #endregion

        // #region ternary
        int score = 82;
        String result = score >= 50 ? "PASS" : "FAIL";
        System.out.println("Result: " + result);
        // #endregion

        // #region concat
        System.out.println("Total: " + 2 + 3);     // Total: 23  (text first, then joins)
        System.out.println("Total: " + (2 + 3));   // Total: 5   (brackets first)
        System.out.println(2 + 3 + " items");      // 5 items    (numbers first, then text)
        // #endregion
    }
}
