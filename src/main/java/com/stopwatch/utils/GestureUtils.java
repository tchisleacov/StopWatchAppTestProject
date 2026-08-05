package com.stopwatch.utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WrapsElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.Map;

public class GestureUtils {

    private GestureUtils() {
    }

    public static void longPress(AndroidDriver driver, WebElement element, long durationMs) {
        String elementId = unwrapElementId(element);
        driver.executeScript("mobile: longClickGesture", Map.of(
                "elementId", elementId,
                "duration", durationMs
        ));
    }

    private static String unwrapElementId(WebElement element) {
        WebElement real = (element instanceof WrapsElement)
                ? ((WrapsElement) element).getWrappedElement()
                : element;
        return ((RemoteWebElement) real).getId();
    }
}
