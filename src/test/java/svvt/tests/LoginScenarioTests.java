package svvt.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import svvt.base.BaseTest;
import svvt.config.TestConfig;

import static org.junit.jupiter.api.Assertions.*;

public class LoginScenarioTests extends BaseTest {

    private static final long STEP_WAIT = 1500;

    private final By openLoginButton =
            By.xpath("/html/body/app-root/div/div/sidebar/aside/div[2]/button");

    private final By loginWithEmailButton =
            By.xpath("/html/body/app-root/app-register/div/div/div[1]/button[1]");

    private final By emailInput =
            By.xpath("//*[@id='section-login']/div/form/div[1]/input");

    private final By passwordInput =
            By.xpath("//*[@id='section-login']/div/form/div[2]/input");

    private final By loginButton =
            By.xpath("//*[@id='section-login']/div/button");

    private final By userAvatar =
            By.xpath("//aside//img");

    // local pause forlgoin
    private void stepPause() {
        try {
            Thread.sleep(STEP_WAIT);
        } catch (InterruptedException ignored) {}
    }

    private void openLoginForm() {
        driver.get(TestConfig.WEBAPP_URL);
        stepPause();

        wait.until(ExpectedConditions.elementToBeClickable(openLoginButton)).click();
        stepPause();

        wait.until(ExpectedConditions.elementToBeClickable(loginWithEmailButton)).click();
        stepPause();

        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        stepPause();
    }

    private void fillLogin(String email, String password) {
        driver.findElement(emailInput).clear();
        stepPause();
        driver.findElement(emailInput).sendKeys(email);
        stepPause();

        driver.findElement(passwordInput).clear();
        stepPause();
        driver.findElement(passwordInput).sendKeys(password);
        stepPause();
    }

    private void submitLogin() {
        stepPause();
        driver.findElement(loginButton).click();
        stepPause();
    }

    @Test
    void login_with_username_should_fail() {
        openLoginForm();
        fillLogin("nedzad123", "somePassword");
        submitLogin();

        assertTrue(driver.findElements(userAvatar).isEmpty());
    }

    @Test
    void login_with_email_no_password_should_fail() {
        openLoginForm();
        fillLogin(TestConfig.LOGIN_EMAIL, "");
        submitLogin();

        assertTrue(driver.findElements(userAvatar).isEmpty());
    }

    @Test
    void login_with_wrong_password_should_fail() {
        openLoginForm();
        fillLogin(TestConfig.LOGIN_EMAIL, "WrongPassword123");
        submitLogin();

        assertTrue(driver.findElements(userAvatar).isEmpty());
    }

    @Test
    void login_with_empty_email_should_fail() {
        openLoginForm();
        fillLogin("", "somePassword");
        submitLogin();

        assertTrue(driver.findElements(userAvatar).isEmpty());
    }

    @Test
    void login_with_correct_credentials_should_succeed() {
        openLoginForm();
        fillLogin(TestConfig.LOGIN_EMAIL, TestConfig.LOGIN_PASSWORD);
        submitLogin();

        assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(userAvatar))
                        .isDisplayed()
        );
    }
}
