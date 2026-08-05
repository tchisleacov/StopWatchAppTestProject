package com.stopwatch.tests;

import com.stopwatch.pages.MainPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.awt.*;

import static com.stopwatch.utils.TimerUtils.waitForMs;
import static com.stopwatch.utils.TimerUtils.waitForSeconds;

public class DrawerTest extends BaseTest{

    private MainPage mainPage;

    @BeforeMethod
    public void initPages() {
        mainPage = new MainPage(driver);
    }

    @Test
    public void drawerOpensOnGrabTap() {
        mainPage.openDrawer();
        Assert.assertEquals(mainPage.getActionBarTitle(), "The Simplest Stopwatch 2");
    }

    @Test
    public void changesTileBackgroundColor() throws InterruptedException {
        mainPage.openDrawer();
        Color before = mainPage.getTileBackgroundColor();
        mainPage.pickBackgroundColor(0);
        waitForMs(300);
        Color after = mainPage.getTileBackgroundColor();
        Assert.assertNotEquals(after, before,
                "Tile background color should change. Was: " + before + ", now: " + after);
        Assert.assertTrue(after.getRed() > after.getGreen() && after.getRed() > after.getBlue(),
                "Expected red-dominant color. Got R=" + after.getRed()
                        + " G=" + after.getGreen()
                        + " B=" + after.getBlue());
    }

    @Test
    public void togglesTheme() throws InterruptedException {
        Color before = mainPage.getRootBackgroundColor();
        mainPage.openDrawer()
                .toggleTheme();
        waitForMs(500);
        Color after = mainPage.getRootBackgroundColor();
        Assert.assertNotEquals(after, before,
                "Theme toggle should change root background color. Was: " + before + ", now: " + after);
    }

    @Test
    public void termsConditionsOpensExternalApp() throws InterruptedException {
        mainPage.openDrawer()
                .openOverflowMenu()
                .selectTermsAndConditions();
        waitForSeconds(1);
        String externalPackage = driver.getCurrentPackage();
        Assert.assertNotEquals(externalPackage, "toplab18.app.simpleststopwatch2",
                "Tapping Terms & Conditions should launch external app. Still in AUT: " + externalPackage);
        driver.navigate().back();
        Thread.sleep(500);
        String currentPackage = driver.getCurrentPackage();
        Assert.assertEquals(currentPackage, "toplab18.app.simpleststopwatch2",
                "System back should return to AUT. Now in: " + currentPackage);
    }
}
