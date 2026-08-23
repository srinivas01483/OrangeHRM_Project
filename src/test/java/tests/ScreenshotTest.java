package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import utils.DriverFactory;
import utils.ScreenshotUtils;

public class ScreenshotTest extends BaseTest {

    @Test
    public void verifyScreenshot() {

        ScreenshotUtils.takeScreenshot(
                DriverFactory.getDriver(),
                "orangehrm-homepage"
        );
    }
}