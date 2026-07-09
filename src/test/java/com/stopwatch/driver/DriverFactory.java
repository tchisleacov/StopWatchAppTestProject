package com.stopwatch.driver;

import com.stopwatch.config.Configuration;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import java.io.File;
import java.net.URI;
import java.net.URL;

public class DriverFactory {

    public static AndroidDriver createDriver(){
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(Configuration.get("platform.name"))
                .setPlatformVersion(Configuration.get("platform.version"))
                .setDeviceName(Configuration.get("device.name"))
                .setAutomationName(Configuration.get("automation.name"))
                .setApp(new File(Configuration.get("app.path")).getAbsolutePath());
        try {
            URL url = URI.create(Configuration.get("appium.url")).toURL();
            return new AndroidDriver(url, options);
        } catch (Exception e) {
            throw new RuntimeException("Failed to start Appium driver", e);
        }
    }
}
