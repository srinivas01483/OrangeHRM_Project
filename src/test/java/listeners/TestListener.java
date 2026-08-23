package listeners;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utils.DriverFactory;
import utils.ScreenshotUtils;

import java.io.ByteArrayInputStream;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        WebDriver driver =
                DriverFactory.getDriver();

        String testName =
                result.getName();

        ScreenshotUtils.takeScreenshot(
                driver,
                testName
        );

        byte[] screenshot =
                ((TakesScreenshot) driver)
                        .getScreenshotAs(
                                OutputType.BYTES
                        );

        Allure.addAttachment(
                "Failure Screenshot",
                "image/png",
                new ByteArrayInputStream(screenshot),
                ".png"
        );
    }
}