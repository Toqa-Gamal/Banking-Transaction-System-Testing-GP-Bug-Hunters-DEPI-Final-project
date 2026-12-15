package com.demowebshop.common;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import java.time.Duration;

/**
 * Shared Chrome base test (one fresh browser per test method).
 * Tests that use {@code soft} must finish with {@code soft.assertAll()}.
 */
public class BaseTest {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected SoftAssert soft;

    protected final String BASE_URL = "https://demowebshop.tricentis.com/";

    @BeforeMethod
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(90));

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        soft = new SoftAssert();

        driver.get(BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                driver = null;
            }
        }
    }
}
