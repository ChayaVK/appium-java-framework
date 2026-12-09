package com.qamadeeasy.ch16;

public class FinalDemo {

    // #region final
    static final String APPIUM_URL = "http://127.0.0.1:4723";   // a constant

    static final class Config {          // final class: nobody can extend it
        final int timeout;               // set once, in the constructor

        Config(int timeout) {
            this.timeout = timeout;
        }
    }
    // #endregion

    public static void main(String[] args) {
        Config c = new Config(10);
        System.out.println(APPIUM_URL + " waits " + c.timeout + "s");
        // c.timeout = 20;   // error: final field
    }
}
