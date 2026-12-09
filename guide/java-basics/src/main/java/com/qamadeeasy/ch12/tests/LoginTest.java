package com.qamadeeasy.ch12.tests;

// #region import
import com.qamadeeasy.ch12.pages.LoginPage;   // bring in a class from another package

public class LoginTest {

    public static void main(String[] args) {
        LoginPage page = new LoginPage();
        System.out.println(page.screenName);   // public: OK
        page.login("qauser");
        // System.out.println(page.appId);       // error: protected
        // System.out.println(page.section);     // error: package-only
        // System.out.println(page.secretToken); // error: private
    }
}
// #endregion
