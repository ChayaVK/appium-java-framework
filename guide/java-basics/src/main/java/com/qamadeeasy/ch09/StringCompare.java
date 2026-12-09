package com.qamadeeasy.ch09;

public class StringCompare {

    public static void main(String[] args) {
        // #region equals
        String expected = "Login";
        String actual = new String("Login");     // the same text, made separately

        System.out.println(actual == expected);          // false: different boxes
        System.out.println(actual.equals(expected));     // true: same text
        System.out.println("LOGIN".equalsIgnoreCase(expected)); // true
        // #endregion
    }
}
