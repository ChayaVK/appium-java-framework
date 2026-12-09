package com.qamadeeasy.ch10;

public class MethodsDemo {

    // #region simple
    static void printLine() {
        System.out.println("------------------------------");
    }
    // #endregion

    // #region params
    static void login(String username, String password) {
        System.out.println("Logging in as " + username + " with password " + password);
    }
    // #endregion

    // #region returns
    static double applyDiscount(double price, int percent) {
        double discount = price * percent / 100;
        return price - discount;
    }

    static boolean isValidEmail(String email) {
        return email.contains("@") && email.contains(".");
    }
    // #endregion

    // #region overload
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }
    // #endregion

    // #region varargs
    static int countFailures(String... results) {
        int failures = 0;
        for (String r : results) {
            if (r.equals("FAIL")) failures++;
        }
        return failures;
    }
    // #endregion

    public static void main(String[] args) {
        // #region calls
        printLine();
        login("qauser", "Pass@123");
        double finalPrice = applyDiscount(1000, 10);
        System.out.println("Price after 10% off: " + finalPrice);
        System.out.println(isValidEmail("asha@qamadeeasy.shop"));
        System.out.println(isValidEmail("asha-at-shop"));
        System.out.println(add(2, 3) + " " + add(2.5, 1.5) + " " + add(1, 2, 3));
        System.out.println("Failures: " + countFailures("PASS", "FAIL", "PASS", "FAIL"));
        printLine();
        // #endregion
    }
}
