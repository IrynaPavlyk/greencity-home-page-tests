package com.greencity.base;

import com.greencity.util.TestData;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Slf4j
public abstract class BaseTest {

    protected static WebDriver driver;
    protected static WebDriverWait wait;
    public static JavascriptExecutor js;

    @BeforeAll
    static void setUpAll() {
        log.info("Initializing WebDriver and setting up Chrome options.");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--lang=en-GB");
        if (System.getenv("GITHUB_ACTIONS") != null) {
            options.addArguments("--headless=new");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--window-size=1920,1080");
        }

        //--- Початок ---
        // Цей код потрібний для закриття діалогового вікна геолокації,
        // яке з'являється при переході на сторінку Places
        // Створюємо карту налаштувань браузера
        Map<String, Object> prefs = new HashMap<>();
        // 1 - Дозволити автоматично, 2 - Блокувати автоматично
        prefs.put("profile.default_content_setting_values.geolocation", 2);
        options.setExperimentalOption("prefs", prefs);
        //--- Кінець ---

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        js = (JavascriptExecutor) driver;
        log.info("WebDriver and Chrome initialized successfully.");
    }

    @BeforeEach
    public void setUp() {
        log.info("Navigating to the Home URL: {}", TestData.HOME_URL);
        driver.manage().deleteAllCookies();
        driver.navigate().to(TestData.HOME_URL);
        log.info("Wait until page is fully downloaded and ready for testing");
        wait.until(ExpectedConditions.visibilityOfElementLocated(TestData.ADVERTISING_PICTURE));
    }

    @AfterAll
    public static void tearDown() {
        log.info("Closing WebDriver.");
        if (driver != null) {
            driver.quit();
        }
        log.info("WebDriver closed successfully.");
    }

    // Спеціальне розширення JUnit 5 для автоматичного перехоплення помилок та зняття скріншотів
    @RegisterExtension
    public TestWatcher watcher = new TestWatcher() {
        @Override
        public void testFailed(ExtensionContext context, Throwable cause) {
            log.warn("Test '{}' FAILED. Reason: {}. Capturing screenshot...",
                    context.getDisplayName(), cause.getMessage());
            if (driver != null) {
                takeScreenshot(context.getDisplayName());
            }
        }
        @Override
        public void testSuccessful(ExtensionContext context) {
            log.info("Test '{}' PASSED successfully.", context.getDisplayName());
        }
    };

    private void takeScreenshot(String testName) {
        String time = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
        try {
            File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path dir = Paths.get("target", "screenshots");
            //Create directories if they don't exist
            Files.createDirectories(dir);
            Files.copy(screenshotFile.toPath(), dir.resolve(time + sanitizeFileName(testName) + ".png"));
            log.debug("Screenshot saved.");
        } catch (IOException e) {
            log.warn("Failed to capture screenshot: {}", e.getMessage());
        }
    }

    private String sanitizeFileName(String name) {
        return name.replaceAll("[^\\p{L}\\p{N}_-]", "_");
    }
}
