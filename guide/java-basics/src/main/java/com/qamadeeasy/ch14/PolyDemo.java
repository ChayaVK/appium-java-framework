package com.qamadeeasy.ch14;

public class PolyDemo {

    // #region param
    static void runSmoke(Device device) {             // accepts ANY kind of Device
        device.startApp();
        System.out.println("Smoke tests passed on " + device.name());
    }
    // #endregion

    public static void main(String[] args) {
        // #region upcast
        Device d = new AndroidPhone();  // parent type on the left, child object on the right
        d.startApp();                   // Java runs AndroidPhone's version
        // d.pressBack();               // error: the Device type doesn't know this method
        // #endregion

        // #region loop
        Device[] devices = {new AndroidPhone(), new IPhone(), new Device()};
        for (Device each : devices) {
            runSmoke(each);
        }
        // #endregion

        // #region downcast
        if (d instanceof AndroidPhone android) {   // check, then use it as AndroidPhone
            android.pressBack();
        }
        // #endregion
    }
}
