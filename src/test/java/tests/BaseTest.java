package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.ScreenshotsUtil;

//Base class for all test classes

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get("https://blazedemo.com");
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        // Capture screenshot if test fails
        if (ITestResult.FAILURE == result.getStatus()) {
            ScreenshotsUtil.captureScreenshot(driver,
                    result.getName());
        }

        driver.quit();
    }
}
