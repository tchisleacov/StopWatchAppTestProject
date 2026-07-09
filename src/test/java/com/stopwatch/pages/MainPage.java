package com.stopwatch.pages;

import com.stopwatch.utils.ColorUtils;
import com.stopwatch.utils.GestureUtils;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.awt.*;

public class MainPage {
    private final AndroidDriver driver;

    @AndroidFindBy(id = "toplab18.app.simpleststopwatch2:id/tv_digits")
    private WebElement timerLocator;

    @AndroidFindBy(id = "toplab18.app.simpleststopwatch2:id/tv_grab")
    private WebElement drawerHandle;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='android:id/action_bar_title']")
    private WebElement actionBarTitle;

    @AndroidFindBy(id = "toplab18.app.simpleststopwatch2:id/FLDayMode")
    private WebElement themeToggle;

    @AndroidFindBy(id = "toplab18.app.simpleststopwatch2:id/RL_main")
    private WebElement rootLayout;

    @AndroidFindBy(accessibility = "More options")
    private WebElement overflowMenu;

    @AndroidFindBy(xpath = "//android.widget.TextView[@resource-id='android:id/title' and @text='Terms & Conditions']")
    private WebElement termsConditions;

    public MainPage(AndroidDriver driver){
        this.driver = driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver), this);
    }

    public String getTime() {
        return timerLocator.getText();
    }

    @Step("Tap stopwatch")
    public MainPage tapStartStopWatch() {
        timerLocator.click();
        return this;
    }

    @Step("Long-press stopwatch")
    public MainPage longPressStopwatch() {
        GestureUtils.longPress(driver, timerLocator, 1000);
        return this;
    }

    @Step("Open drawer")
    public MainPage openDrawer() {
        drawerHandle.click();
        return this;
    }

    public String getActionBarTitle(){
        return actionBarTitle.getText();
    }

    @Step("Pick background color, swatch index = {swatchIndex}")
    public MainPage pickBackgroundColor(int swatchIndex) {
        String xpath = String.format(
                "//android.widget.LinearLayout[@resource-id='toplab18.app.simpleststopwatch2:id/ll_BGColor']" +
                        "/android.widget.LinearLayout[%d]",
                swatchIndex + 1
        );
        driver.findElement(By.xpath(xpath)).click();
        return this;
    }

    @Step("Read tile background color")
    public Color getTileBackgroundColor() {
        return ColorUtils.getElementPixel(timerLocator, 0.5, 0.2);
    }

    @Step("Toggle theme")
    public MainPage toggleTheme() {
        themeToggle.click();
        return this;
    }

    @Step("Read root background color")
    public Color getRootBackgroundColor() {
        return ColorUtils.getElementPixel(rootLayout, 0.5, 0.9);
    }

    @Step("Open overflow menu")
    public MainPage openOverflowMenu() {
        overflowMenu.click();
        return this;
    }

    @Step("Select 'Terms & Conditions'")
    public MainPage selectTermsAndConditions() {
        termsConditions.click();
        return this;
    }
}
