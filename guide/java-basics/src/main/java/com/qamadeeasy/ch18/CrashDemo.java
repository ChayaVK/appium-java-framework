package com.qamadeeasy.ch18;

public class CrashDemo {

    public static void main(String[] args) {
        System.out.println("Step 1: open the Products screen");
        String price = "Rs.1,299";
        int value = Integer.parseInt(price);      // this text is not a number
        System.out.println("Step 2: never printed " + value);
    }
}
