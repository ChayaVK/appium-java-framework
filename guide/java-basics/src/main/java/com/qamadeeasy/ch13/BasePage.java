package com.qamadeeasy.ch13;

// #region base
public class BasePage {

    protected String pageName;

    public BasePage(String pageName) {
        this.pageName = pageName;
        System.out.println("BasePage ready for " + pageName);
    }

    public void open() {
        System.out.println("Opening the " + pageName + " screen");
    }

    public void takeScreenshot() {
        System.out.println("Saved a screenshot of the " + pageName + " screen");
    }

    public String getHelpText() {
        return "General help";
    }
}
// #endregion
