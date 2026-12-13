package com.kabeel.framework.utils;

import com.kabeel.framework.config.ConfigReader;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Full-page screenshots, saved to test-outputs/screenshots and attached to Allure. */
public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    /** @return the saved file path, or null if the screenshot could not be taken */
    public static String capture(WebDriver driver, String name) {
        if (driver == null) return null;
        try {
            byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            Path dir = Paths.get(ConfigReader.outputDir(), "screenshots");
            Files.createDirectories(dir);
            Path file = dir.resolve(name.replaceAll("[^a-zA-Z0-9._-]", "_") + "_" + System.currentTimeMillis() + ".png");
            Files.write(file, bytes);
            Allure.addAttachment(name, "image/png", new ByteArrayInputStream(bytes), "png");
            return file.toAbsolutePath().toString();
        } catch (IOException | RuntimeException e) {
            Log.warn("Could not take screenshot '" + name + "': " + e.getMessage());
            return null;
        }
    }
}
