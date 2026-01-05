package svvt.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import svvt.base.BaseTest;
import svvt.config.TestConfig;

import static org.junit.jupiter.api.Assertions.*;

public class RegistrationScenarioTests extends BaseTest {

    private static final long STEP_WAIT = 1200;

    private final By signInButton =
            By.xpath("/html/body/app-root/div/div/sidebar/aside/div[2]/button");
    private final By signUpTextLink =
            By.xpath("/html/body/app-root/app-register/div/div/div[2]/div[3]/div/span");
    private final By emailInput =
            By.xpath("/html/body/app-root/create-account/app-auth-layout/div/main/section/div/div/form/div[1]/input");
    private final By passwordInput =
            By.xpath("/html/body/app-root/create-account/app-auth-layout/div/main/section/div/div/form/div[2]/input");
    private final By nextButton =
            By.xpath("/html/body/app-root/create-account/app-auth-layout/div/main/section/div/div/button");
    private final By resendCodeButton =
            By.xpath("/html/body/app-root/signup-confirmation/app-auth-layout/div/main/section/div/div/button[1]");
    private final By finishButton =
            By.xpath("/html/body/app-root/signup-confirmation/app-auth-layout/div/main/section/div/div/button[2]");
    private final By backButton =
            By.xpath("/html/body/app-root/signup-confirmation/app-auth-layout/div/header/a[1]");
    private final By loginLinkOnConfirmation =
            By.xpath("/html/body/app-root/signup-confirmation/app-auth-layout/div/app-auth-footer/footer/div/p/a");
    private void stepPause() {
        try { Thread.sleep(STEP_WAIT); } catch (InterruptedException ignored) {}
    }

    private void openSignupForm() {
        driver.get(TestConfig.WEBAPP_URL);
        stepPause();

        wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
        stepPause();

        wait.until(ExpectedConditions.elementToBeClickable(signUpTextLink)).click();
        stepPause();

        wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        stepPause();
    }

    private void fillSignup(String email, String password) {
        driver.findElement(emailInput).clear();
        stepPause();
        driver.findElement(emailInput).sendKeys(email);
        stepPause();

        driver.findElement(passwordInput).clear();
        stepPause();
        driver.findElement(passwordInput).sendKeys(password);
        stepPause();
    }

    private void clickNext() {
        stepPause();
        driver.findElement(nextButton).click();
        stepPause();
    }

    private boolean isOnConfirmationPage() {
        // Robust check: any of these elements existing means confirmation page loaded
        return !driver.findElements(resendCodeButton).isEmpty()
                || !driver.findElements(finishButton).isEmpty()
                || !driver.findElements(loginLinkOnConfirmation).isEmpty();
    }

    @Test
    void register_form_opens_and_fields_exist() {
        openSignupForm();

        assertTrue(driver.findElement(emailInput).isDisplayed());
        assertTrue(driver.findElement(passwordInput).isDisplayed());
        assertTrue(driver.findElement(nextButton).isDisplayed());
    }

    @Test
    void register_empty_fields_should_not_proceed() {
        openSignupForm();
        clickNext();

        // Should still be on signup form
        assertTrue(driver.findElement(emailInput).isDisplayed());
        assertFalse(isOnConfirmationPage());
    }

    @Test
    void register_invalid_email_should_not_proceed() {
        openSignupForm();
        fillSignup("invalid-email", "ValidPass123!");
        clickNext();

        assertTrue(driver.findElement(emailInput).isDisplayed());
        assertFalse(isOnConfirmationPage());
    }

    @Test
    void register_weak_password_should_not_proceed() {
        openSignupForm();
        fillSignup("test+" + System.currentTimeMillis() + "@example.com", "password");
        clickNext();

        assertTrue(driver.findElement(passwordInput).isDisplayed());
        assertFalse(isOnConfirmationPage());
    }

    @Test
    void register_valid_details_reaches_confirmation_page() {
        openSignupForm();

        // unique email each run so it doesn't say "already used"
        String uniqueEmail = "test+" + System.currentTimeMillis() + "@example.com";
        String strongPass = "StrongPass1!";

        fillSignup(uniqueEmail, strongPass);
        clickNext();

        // Confirmation page should appear
        assertTrue(isOnConfirmationPage());


    }

    @Test
    void confirmation_page_loop_behavior_is_detected() {
        // We must reach confirmation page first
        openSignupForm();
        String uniqueEmail = "test+" + System.currentTimeMillis() + "@example.com";
        fillSignup(uniqueEmail, "StrongPass1!");
        clickNext();

        assertTrue(isOnConfirmationPage());

        // Resend should be clickable
        if (!driver.findElements(resendCodeButton).isEmpty()) {
            wait.until(ExpectedConditions.elementToBeClickable(resendCodeButton)).click();
            stepPause();
        }

        // Clicking Finish without code usually loops/does nothing
        if (!driver.findElements(finishButton).isEmpty()) {
            driver.findElement(finishButton).click();
            stepPause();

            // We EXPECT still on confirmation page (bug/loop)
            assertTrue(isOnConfirmationPage(), "Finish did not complete registration (loop/blocked)");
        }

        // Back button sometimes doesn't work - just check it exists/clickable if present
        if (!driver.findElements(backButton).isEmpty()) {
            driver.findElement(backButton).click();
            stepPause();
            // Don’t assert navigation because you said it’s unreliable; just documenting the behavior
        }

        // Login link exists (if present)
        if (!driver.findElements(loginLinkOnConfirmation).isEmpty()) {
            assertTrue(driver.findElement(loginLinkOnConfirmation).isDisplayed());
        }
    }
}
