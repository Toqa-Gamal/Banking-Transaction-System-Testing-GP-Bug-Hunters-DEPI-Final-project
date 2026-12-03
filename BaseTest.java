package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

public class BaseTest {

    protected WebDriver driver;
    protected SoftAssert soft;

    @BeforeMethod
    public void start() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        soft = new SoftAssert();
        driver.get("https://demowebshop.tricentis.com/");
    }

    @AfterMethod(alwaysRun = true)
    public void finish() {
        if (driver != null) {
            driver.quit();
        }
    }

}
