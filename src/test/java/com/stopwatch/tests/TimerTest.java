package com.stopwatch.tests;

import com.stopwatch.pages.MainPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.stopwatch.utils.TimerUtils.waitForMs;

public class TimerTest extends BaseTest{

    private MainPage mainPage;

    @BeforeMethod
    public void initPage(){
        mainPage = new MainPage(driver);
    }

    @Test
    public void timerStartsOnTap() throws InterruptedException {
        mainPage.tapStartStopWatch();
        waitForMs(1500);
        String time = mainPage.getTime();
        Assert.assertNotEquals(time, "00:00.00",
                "Timer should have advanced after tap");
        Assert.assertTrue(time.matches("^\\d{2}:\\d{2}\\.\\d{2}$"),
                "Timer format should be MM:SS.cc, but got: " + time);
    }

    @Test
    public void timerPausesOnSecondTap() throws InterruptedException {
        mainPage.tapStartStopWatch();
        waitForMs(1500);
        mainPage.tapStartStopWatch();
        String timeAtPause = mainPage.getTime();
        waitForMs(1000);
        String timeAfterWaiting = mainPage.getTime();
        Assert.assertEquals(timeAfterWaiting, timeAtPause,
                "Paused timer must not advance. Was " + timeAtPause + ", now " + timeAfterWaiting);
    }

    @Test
    public void resetViaLongPress() throws InterruptedException {
        mainPage.tapStartStopWatch();
        waitForMs(1500);
        Assert.assertNotEquals(mainPage.getTime(), "00:00.00",
                "Precondition failed: timer should be running before long-press");
        mainPage.tapStartStopWatch()
                .longPressStopwatch();
        String timeAfterReset = mainPage.getTime();
        Assert.assertEquals(timeAfterReset, "00:00.00",
                "Timer should reset to 00:00.00 after long-press, but got: " + timeAfterReset);
        waitForMs(1000);
        String timeAfterWait = mainPage.getTime();
        Assert.assertEquals(timeAfterWait, "00:00.00",
                "After reset, timer must stay at 00:00.00 (be stopped). Now: " + timeAfterWait);
    }

}
