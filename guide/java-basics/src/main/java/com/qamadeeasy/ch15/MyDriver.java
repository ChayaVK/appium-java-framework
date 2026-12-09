package com.qamadeeasy.ch15;

// #region interface
public interface MyDriver {
    void startApp(String appFile);  // no body: only WHAT, not HOW
    String currentScreen();
    void quit();

    default void hideKeyboard() {   // a default method may have a body
        System.out.println("Closing the keyboard");
    }
}
// #endregion
