package com.qamadeeasy.ch12.pages;

// #region modifiers
public class LoginPage {

    public String screenName = "Login";        // everyone can see it
    protected String appId = "com.qamadeeasy.shop"; // this package + child classes
    String section = "auth";                   // (no word) this package only
    private String secretToken = "abc123";     // this class only

    public void login(String username) {
        System.out.println("Login as " + username + " using token " + secretToken);
    }
}
// #endregion
