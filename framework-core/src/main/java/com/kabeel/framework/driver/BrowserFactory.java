package com.kabeel.framework.driver;

import com.kabeel.framework.config.ConfigReader;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URI;

/**
 * Creates a {@link WebDriver} for a browser name. Selenium Manager downloads the matching driver binary automatically.
 * To support a new browser, add a case here and nowhere else.
 */
public final class BrowserFactory {

    private BrowserFactory() {
    }

    public static WebDriver create(String browser) {
        MutableCapabilities options = optionsFor(browser);
        String gridUrl = ConfigReader.gridUrl();
        if (!gridUrl.isBlank()) {
            try {
                return new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
            } catch (MalformedURLException e) {
                throw new IllegalArgumentException("Invalid gridUrl: " + gridUrl, e);
            }
        }
        return switch (browser.toLowerCase()) {
            case "chrome" -> new ChromeDriver((ChromeOptions) options);
            case "firefox" -> new FirefoxDriver((FirefoxOptions) options);
            case "edge" -> new EdgeDriver((EdgeOptions) options);
            default -> throw unsupported(browser);
        };
    }

    private static MutableCapabilities optionsFor(String browser) {
        boolean headless = ConfigReader.headless();
        return switch (browser.toLowerCase()) {
            case "chrome" -> {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--disable-notifications", "--remote-allow-origins=*");
                if (headless) options.addArguments("--headless=new", "--window-size=1920,1080");
                yield options;
            }
            case "firefox" -> {
                FirefoxOptions options = new FirefoxOptions();
                if (headless) options.addArguments("-headless", "--width=1920", "--height=1080");
                yield options;
            }
            case "edge" -> {
                EdgeOptions options = new EdgeOptions();
                options.addArguments("--disable-notifications");
                if (headless) options.addArguments("--headless=new", "--window-size=1920,1080");
                yield options;
            }
            default -> throw unsupported(browser);
        };
    }

    private static IllegalArgumentException unsupported(String browser) {
        return new IllegalArgumentException("Unsupported browser: " + browser + " (use chrome, firefox or edge)");
    }
}
