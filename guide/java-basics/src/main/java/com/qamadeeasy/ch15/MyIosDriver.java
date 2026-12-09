package com.qamadeeasy.ch15;

public class MyIosDriver implements MyDriver {
    @Override
    public void startApp(String appFile) {
        System.out.println("[iOS] installing and starting " + appFile);
    }

    @Override
    public String currentScreen() {
        return "Login";
    }

    @Override
    public void quit() {
        System.out.println("[iOS] session closed");
    }

    @Override
    public void hideKeyboard() {    // iOS closes the keyboard differently
        System.out.println("Pressing the Done key");
    }
}
