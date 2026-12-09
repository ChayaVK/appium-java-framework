package com.qamadeeasy.ch13;

// #region child
public class LoginPage extends BasePage {

    public LoginPage() {
        super("Login");                 // run BasePage's constructor first
    }

    public void login(String username, String password) {
        System.out.println("Typing " + username + " and tapping Login");
    }

    @Override
    public String getHelpText() {       // replace the parent's version
        return "Use your username, not your email, to log in";
    }
}
// #endregion
