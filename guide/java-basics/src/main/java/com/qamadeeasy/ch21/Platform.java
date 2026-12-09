package com.qamadeeasy.ch21;

// #region enum
public enum Platform {
    ANDROID, IOS, CLOUD;

    public static Platform from(String text) {
        return Platform.valueOf(text.trim().toUpperCase());
    }
}
// #endregion
