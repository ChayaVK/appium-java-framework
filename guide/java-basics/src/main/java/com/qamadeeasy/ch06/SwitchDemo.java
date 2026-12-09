package com.qamadeeasy.ch06;

public class SwitchDemo {

    public static void main(String[] args) {
        // #region classic
        String platform = "ios";
        switch (platform) {
            case "android":
                System.out.println("Starting UiAutomator2 on the emulator");
                break;
            case "ios":
                System.out.println("Starting XCUITest on the simulator");
                break;
            case "cloud":
                System.out.println("Starting a session on a device farm");
                break;
            default:
                System.out.println("Unknown platform: " + platform);
        }
        // #endregion

        // #region arrow
        int appState = 4;   // the number Appium uses for each app state
        String meaning = switch (appState) {
            case 0 -> "Unknown";
            case 1 -> "Not installed";
            case 2 -> "Not running";
            case 3 -> "Running in the background, paused";
            case 4 -> "Running in the foreground";
            default -> "Running in the background";
        };
        System.out.println(appState + " means: " + meaning);
        // #endregion
    }
}
