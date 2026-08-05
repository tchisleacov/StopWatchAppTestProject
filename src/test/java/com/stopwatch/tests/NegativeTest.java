package com.stopwatch.tests;
import com.stopwatch.pages.MainPage;
import com.stopwatch.utils.TimerUtils;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

import static com.stopwatch.utils.TimerUtils.waitForSeconds;

public class NegativeTest extends BaseTest {

    private MainPage mainPage;

    @BeforeMethod
    public void initPages() {
        mainPage = new MainPage(driver);
    }

    @Test
    public void longPressOnZeroTimerDoesNothing() throws InterruptedException {
        Assert.assertEquals(mainPage.getTime(), "00:00.00",
                "Precondition failed: timer should be at 00:00.00 on fresh app launch");
        mainPage.longPressStopwatch();
        Assert.assertEquals(mainPage.getTime(), "00:00.00",
                "Long-press on 00:00.00 should not change the timer value");
        mainPage.tapStartStopWatch();
        waitForSeconds(1);
        Assert.assertNotEquals(mainPage.getTime(), "00:00.00",
                "After long-press on zero, timer should still respond to regular tap");
    }

    @Test
    public void spamTapsDoNotBreakApp() throws InterruptedException {
        Assert.assertEquals(mainPage.getTime(), "00:00.00",
                "Precondition failed: timer should start at 00:00.00");
        for (int i = 0; i < 10; i++) {
            mainPage.tapStartStopWatch();
            Thread.sleep(100);
        }
        waitForSeconds(1);
        String time1 = mainPage.getTime();
        Assert.assertTrue(time1.matches("^\\d{2}:\\d{2}\\.\\d{2}$"),
                "Timer format should be MM:SS.cc after spam-taps, got: " + time1);
        waitForSeconds(1);
        String time2 = mainPage.getTime();
        boolean stableOrIncreasing = time1.equals(time2) || time1.compareTo(time2) < 0;
        Assert.assertTrue(stableOrIncreasing,
                "After spam-taps timer must be in a consistent state (stopped or running forward). "
                        + "Was: " + time1 + ", now: " + time2);
    }

    @Test
    public void backgroundForegroundPreservesRunningState() throws InterruptedException {
        mainPage.tapStartStopWatch();
        waitForSeconds(2);
        String beforeStr = mainPage.getTime();
        Assert.assertTrue(beforeStr.matches("^\\d{2}:\\d{2}\\.\\d{2}$"),
                "Precondition failed: format broken before background. Got: " + beforeStr);
        long before = TimerUtils.parseToMillis(beforeStr);
        driver.runAppInBackground(Duration.ofSeconds(3));
        String afterStr = mainPage.getTime();
        Assert.assertTrue(afterStr.matches("^\\d{2}:\\d{2}\\.\\d{2}$"),
                "Format broken after foreground. Got: " + afterStr);
        long after = TimerUtils.parseToMillis(afterStr);
        long delta = after - before;
        long expected = 3000;
        long tolerance = 1000;
        Assert.assertTrue(Math.abs(delta - expected) <= tolerance,
                "Timer should have advanced ~3 sec while backgrounded. "
                        + "Before: " + beforeStr + ", after: " + afterStr
                        + ", delta: " + delta + " ms (expected ~" + expected + " ± " + tolerance + ")");
    }
}