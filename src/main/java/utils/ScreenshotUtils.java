package utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScreenshotUtils {

    public static String takeScreenshot(
            WebDriver driver,
            String screenshotName) {

        try {

            TakesScreenshot screenshot =
                    (TakesScreenshot) driver;

            File source =
                    screenshot.getScreenshotAs(
                            OutputType.FILE
                    );

            // Create screenshots folder
            Path destination =
                    Paths.get(
                            "screenshots",
                            screenshotName + ".png"
                    );

            Files.createDirectories(
                    destination.getParent()
            );

            // Copy screenshot and replace existing file
            Files.copy(
                    source.toPath(),
                    destination,
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );

            // Attach screenshot to Allure
            Allure.addAttachment(
                    screenshotName,
                    Files.newInputStream(destination)
            );

            return destination.toString();

        } catch (IOException e) {

            e.printStackTrace();

            return null;
        }
    }
}