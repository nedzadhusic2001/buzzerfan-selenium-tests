package svvt.base;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    protected void pause(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();

        // ✅ Force using your installed Chrome (avoids Selenium cached binary crash on macOS 12)
        options.setBinary("/Applications/Google Chrome.app/Contents/MacOS/Google Chrome");

        // ✅ IMPORTANT: do NOT use user-data-dir unless you REALLY need persistent login
        // options.addArguments("user-data-dir=/Users/nelehusic/selenium-chrome");
        // options.addArguments("profile-directory=Default");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    protected WebElement visible(By by) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(by));
    }

    protected WebElement clickable(By by) {
        return wait.until(ExpectedConditions.elementToBeClickable(by));
    }

    protected void safeClick(By by) {
        try {
            clickable(by).click();
        } catch (ElementClickInterceptedException e) {
            WebElement el = driver.findElement(by);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);
        }
    }

    protected void type(By by, String text) {
        WebElement el = visible(by);
        el.clear();
        el.sendKeys(text);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) driver.quit();
    }
}
