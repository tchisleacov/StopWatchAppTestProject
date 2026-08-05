package com.stopwatch.tests;

import com.stopwatch.config.Configuration;
import com.stopwatch.driver.DriverFactory;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.qameta.allure.Attachment;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.Properties;

public class BaseTest {

    protected AndroidDriver driver;
    private static AppiumDriverLocalService appiumService;

    @BeforeSuite
    public void startAppiumServer(){
        setupAllureEnvironment();
        copyAllureCategories();
        appiumService = new AppiumServiceBuilder()
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        appiumService.start();
    }

    @AfterSuite
    public void stopAppiumServer() {
        if (appiumService != null && appiumService.isRunning()) {
            appiumService.stop();
        }
    }

    @BeforeMethod
    public void setUp(){
        driver = DriverFactory.createDriver();
        driver.setSetting("waitForIdleTimeout", 0);
        dismissWelcomeDialogIfPresent();
    }

    @AfterMethod
    public void tearDown(ITestResult result){
        if(driver != null){
            if (result.getStatus() == ITestResult.FAILURE) {
                attachScreenshot();
            }
            driver.quit();
        }
    }

    @Attachment(value = "Screenshot on failure", type = "image/png")
    private byte[] attachScreenshot() {
        try {
            return driver.getScreenshotAs(OutputType.BYTES);
        } catch (Exception e) {
            return new byte[0];
        }
    }

    private void dismissWelcomeDialogIfPresent() {
        try {
            WebElement laterButton = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.elementToBeClickable(
                            By.id("android:id/button3")
                    ));
            laterButton.click();
        } catch (TimeoutException ignored) {
        }
    }

    private void setupAllureEnvironment() {
        try {
            Files.createDirectories(Paths.get("target/allure-results"));
            Properties props = new Properties();
            props.setProperty("OS", System.getProperty("os.name"));
            props.setProperty("Java Version", System.getProperty("java.version"));
            props.setProperty("Platform", Configuration.get("platform.name"));
            props.setProperty("Platform Version", Configuration.get("platform.version"));
            props.setProperty("Device", Configuration.get("device.name"));
            props.setProperty("Automation Engine", Configuration.get("automation.name"));

            try (OutputStream out = new FileOutputStream("target/allure-results/environment.properties")) {
                props.store(out, "Allure Environment Properties");
            }
        } catch (IOException e) {
            System.err.println("Failed to create environment.properties: " + e.getMessage());
        }
    }

    private void copyAllureCategories() {
        try {
            if (Files.exists(Paths.get("src/test/resources/categories.json"))) {
                Files.copy(
                        Paths.get("src/test/resources/categories.json"),
                        Paths.get("target/allure-results/categories.json"),
                        StandardCopyOption.REPLACE_EXISTING
                );
            }
        } catch (IOException e) {
            System.err.println("Failed to copy categories.json: " + e.getMessage());
        }
    }
}
