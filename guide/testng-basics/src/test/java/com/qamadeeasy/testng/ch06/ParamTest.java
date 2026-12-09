package com.qamadeeasy.testng.ch06;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParamTest {

    // #region params
    @Parameters({"platform", "appiumUrl"})
    @Test
    public void showSettings(String platform,
                             @Optional("http://127.0.0.1:4723") String appiumUrl) {
        System.out.println("Running on " + platform + " through " + appiumUrl);
    }
    // #endregion
}
