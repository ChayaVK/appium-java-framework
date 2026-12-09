package com.qamadeeasy.ch18;

public class TryCatchDemo {

    public static void main(String[] args) {
        // #region trycatch
        System.out.println("Step 1: open the Products screen");
        try {
            int value = Integer.parseInt("Rs.1,299");
            System.out.println("Price is " + value);
        } catch (NumberFormatException e) {
            System.out.println("Could not read the price: " + e.getMessage());
        }
        System.out.println("Step 2: the program carries on");
        // #endregion

        // #region multi
        String[] items = {"Phone Stand"};
        try {
            System.out.println(items[2].length());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("No such item: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Something else went wrong: " + e);
        }
        // #endregion

        // #region finally
        try {
            System.out.println("Session started, running steps...");
            String text = null;
            System.out.println(text.length());     // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Step failed: text was null");
        } finally {
            System.out.println("finally: driver.quit() (always runs)");
        }
        // #endregion
    }
}
