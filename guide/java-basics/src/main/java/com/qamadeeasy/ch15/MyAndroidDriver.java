package com.qamadeeasy.ch15;

// #region impl
public class MyAndroidDriver implements MyDriver {
    private String app = "";

    @Override
    public void startApp(String appFile) {
        app = appFile;
        System.out.println("[Android] installing and starting " + appFile);
    }

    @Override
    public String currentScreen() {
        return app.endsWith(".apk") ? "Login" : "Nothing open";
    }

    @Override
    public void quit() {
        System.out.println("[Android] session closed");
    }
}
// #endregion
