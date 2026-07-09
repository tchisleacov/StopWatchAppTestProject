package com.stopwatch.tests;

import com.stopwatch.pages.MainPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SmokeTest extends BaseTest{

    private MainPage mainPage;

    @BeforeMethod
    public void initPage(){
        mainPage = new MainPage(driver);
    }

    @Test
    public void appLaunchesWithInitialTime() {
        Assert.assertEquals(mainPage.getTime(), "00:00.00");
    }
}
