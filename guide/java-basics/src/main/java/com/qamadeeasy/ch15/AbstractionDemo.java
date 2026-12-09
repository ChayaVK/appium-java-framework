package com.qamadeeasy.ch15;

public class AbstractionDemo {

    public static void main(String[] args) {
        // #region use
        BaseTest test = new LoginTest();
        test.run();

        MyDriver driver = new MyAndroidDriver();  // interface type, class object
        driver.startApp("QAMadeEasyShop.apk");
        System.out.println("Screen: " + driver.currentScreen());
        driver.hideKeyboard();                    // the default method
        driver.quit();

        driver = new MyIosDriver();               // swap the platform, same code
        driver.startApp("QAMadeEasyShop.app");
        driver.hideKeyboard();                    // iOS's own version
        driver.quit();
        // #endregion
    }
}
