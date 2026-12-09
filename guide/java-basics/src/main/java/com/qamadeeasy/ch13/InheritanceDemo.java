package com.qamadeeasy.ch13;

public class InheritanceDemo {

    public static void main(String[] args) {
        // #region use
        LoginPage login = new LoginPage();
        login.open();                 // inherited from BasePage
        login.takeScreenshot();       // inherited from BasePage
        login.login("qauser", "Pass@123");   // its own
        System.out.println(login.getHelpText());

        CartPage cart = new CartPage();
        cart.open();
        cart.applyCoupon("QA10");
        System.out.println(cart.getHelpText());
        // #endregion
    }
}
