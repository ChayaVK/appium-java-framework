package com.qamadeeasy.ch21;

public class EnumDemo {

    // #region rich
    enum Status {
        PASS("✔"), FAIL("✘"), SKIP("–");

        private final String symbol;

        Status(String symbol) {
            this.symbol = symbol;
        }

        public String symbol() {
            return symbol;
        }
    }
    // #endregion

    public static void main(String[] args) {
        // #region use
        Platform p = Platform.from("ios");
        switch (p) {
            case ANDROID -> System.out.println("Start UiAutomator2");
            case IOS -> System.out.println("Start XCUITest");
            case CLOUD -> System.out.println("Start a device farm session");
        }
        for (Platform each : Platform.values()) {
            System.out.print(each + " ");
        }
        System.out.println();
        System.out.println(Status.FAIL + " " + Status.FAIL.symbol());
        // #endregion
    }
}
