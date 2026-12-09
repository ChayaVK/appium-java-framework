package com.qamadeeasy.ch04;

public class AllTypes {

    public static void main(String[] args) {
        byte retries = 3;                 // -128 to 127
        short waitSeconds = 30;           // up to 32,767
        int orderCount = 125000;          // the usual whole number
        long appDownloads = 9_876_543_210L; // very large: add L at the end
        float rating = 4.5f;              // decimals: add f at the end
        double price = 1299.99;           // the usual decimal number
        char grade = 'A';
        boolean isLoggedIn = false;

        System.out.println(retries + " | " + waitSeconds + " | " + orderCount);
        System.out.println(appDownloads + " | " + rating + " | " + price);
        System.out.println(grade + " | " + isLoggedIn);
    }
}
