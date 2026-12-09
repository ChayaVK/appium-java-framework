package com.qamadeeasy.ch14;

public class IPhone extends Device {
    @Override
    public void startApp() {
        System.out.println("Starting the app on the iPhone simulator");
    }

    @Override
    public String name() {
        return "ios";
    }
}
