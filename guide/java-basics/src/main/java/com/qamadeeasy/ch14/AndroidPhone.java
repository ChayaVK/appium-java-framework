package com.qamadeeasy.ch14;

public class AndroidPhone extends Device {
    @Override
    public void startApp() {
        System.out.println("Starting the app on the Android emulator");
    }

    @Override
    public String name() {
        return "android";
    }

    public void pressBack() {
        System.out.println("Pressed the Android Back key");
    }
}
