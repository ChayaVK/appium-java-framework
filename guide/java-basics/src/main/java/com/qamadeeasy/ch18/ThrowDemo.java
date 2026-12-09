package com.qamadeeasy.ch18;

public class ThrowDemo {

    // #region custom
    static class InvalidTestDataException extends RuntimeException {
        InvalidTestDataException(String message) {
            super(message);
        }
    }
    // #endregion

    // #region throw
    static void setQuantity(int qty) {
        if (qty < 1 || qty > 10) {
            throw new InvalidTestDataException("Quantity must be 1 to 10, got " + qty);
        }
        System.out.println("Quantity set to " + qty);
    }
    // #endregion

    // #region throws
    static void waitABit() throws InterruptedException {   // checked: caller must deal with it
        Thread.sleep(100);
        System.out.println("Waited 100 ms");
    }
    // #endregion

    public static void main(String[] args) throws InterruptedException {
        // #region use
        setQuantity(2);
        try {
            setQuantity(25);
        } catch (InvalidTestDataException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        waitABit();
        // #endregion
    }
}
