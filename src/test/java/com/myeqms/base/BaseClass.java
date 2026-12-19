package com.myeqms.base;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BaseClass {

    public static WebDriver driver;

    public static void setup() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);

        // Implicit wait (applies globally to findElement / findElements)
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    // Navigation commands
    public static void openUrl(String url) {
        driver.get(url);
    }

    public static void navigateTo(String url) {
        driver.navigate().to(url);
    }

    public static void navigateBack() {
        driver.navigate().back();
    }

    public static void navigateForward() {
        driver.navigate().forward();
    }

    public static void refreshPage() {
        driver.navigate().refresh();
    }

    // Explicit wait
    public static WebDriverWait explicitWait(long seconds) {
        return new WebDriverWait(driver, Duration.ofSeconds(seconds));
    }

    // Fluent wait (custom polling interval + ignored exceptions)
    public static WebElement fluentWaitForVisibility(By locator, long timeoutSec, long pollingMillis) {
        Wait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeoutSec))
                .pollingEvery(Duration.ofMillis(pollingMillis))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

        return wait.until(d -> {
            WebElement el = d.findElement(locator);
            return el.isDisplayed() ? el : null;
        });
    }

    // Screenshot capture
    public static String captureScreenshot(String fileName) {
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        Path destPath = Path.of("target/screenshots/" + fileName + "_" + System.currentTimeMillis() + ".png");
        try {
            Files.createDirectories(destPath.getParent());
            Files.copy(src.toPath(), destPath, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save screenshot: " + destPath, e);
        }
        return destPath.toString();
    }

    // Multi-tab / window handling
    public static void openNewTabAndSwitch() {
        driver.switchTo().newWindow(WindowType.TAB);
    }

    public static void openNewWindowAndSwitch() {
        driver.switchTo().newWindow(WindowType.WINDOW);
    }

    public static void switchToTabByIndex(int index) {
        Set<String> handles = driver.getWindowHandles();
        List<String> tabList = new ArrayList<>(handles);
        if (index >= 0 && index < tabList.size()) {
            driver.switchTo().window(tabList.get(index));
        }
    }

    public static void closeCurrentTabAndSwitchToFirst() {
        String current = driver.getWindowHandle();
        Set<String> all = driver.getWindowHandles();
        if (all.size() > 1) {
            driver.close();
            for (String handle : all) {
                if (!handle.equals(current)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
        }
    }

    // Frame handling
    public static void switchToFrameByIndex(int index) {
        driver.switchTo().frame(index);
    }

    public static void switchToFrameByElement(WebElement frameElement) {
        driver.switchTo().frame(frameElement);
    }

    public static void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    public static void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
