package svvt.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import svvt.base.BaseTest;

import static org.junit.jupiter.api.Assertions.*;

public class EditProfileScenarioTests extends BaseTest {

    private static final long STEP_WAIT = 1200;

    private final By profileCardButton =
            By.xpath("/html/body/app-root/div/div/sidebar/aside/app-user-card/div/div");
    private final By profileMenuButton =
            By.xpath("/html/body/app-root/div/div/div/app-profile/div/div/div[2]/app-profile-menu/div");
    private final By editProfileOption =
            By.xpath("/html/body/app-root/div/div/div/app-profile/div/div/div[2]/app-profile-menu/div/div/div[2]");
    private final By usernameInput =
            By.xpath("//*[@id='mat-mdc-dialog-2']/div/div/app-profile-edit/div/div[2]/div[2]/form/div[1]/input");
    private final By firstNameInput =
            By.xpath("//*[@id='mat-mdc-dialog-2']/div/div/app-profile-edit/div/div[2]/div[2]/form/div[2]/input");
    private final By lastNameInput =
            By.xpath("//*[@id='mat-mdc-dialog-2']/div/div/app-profile-edit/div/div[2]/div[2]/form/div[3]/input");
    private final By descriptionBox =
            By.xpath("//*[@id='mat-mdc-dialog-2']/div/div/app-profile-edit/div/div[2]/div[2]/form/div[4]");
    private final By showLinksButton =
            By.xpath("//*[@id='mat-mdc-dialog-3']/div/div/app-profile-edit/div/div[2]/div[4]");
    private final By addLinkButton =
            By.xpath("//*[@id='mat-mdc-dialog-5']/div/div/app-profile-links-modal/div/div[2]/div/div[1]");
    private final By closeLinksWindowButton =
            By.xpath("//*[@id='mat-mdc-dialog-5']/div/div/app-profile-links-modal/div/div[1]/button");

//helpers
    private void stepPause() {
        try { Thread.sleep(STEP_WAIT); } catch (InterruptedException ignored) {}
    }

    private void openProfile() {
        wait.until(ExpectedConditions.elementToBeClickable(profileCardButton)).click();
        stepPause();
    }

    private void openEditProfileModal() {
        openProfile();

        wait.until(ExpectedConditions.elementToBeClickable(profileMenuButton)).click();
        stepPause();

        wait.until(ExpectedConditions.elementToBeClickable(editProfileOption)).click();
        stepPause();

        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
        stepPause();
    }

    @Test
    void edit_profile_modal_opens() {
        openEditProfileModal();
        assertTrue(driver.findElement(usernameInput).isDisplayed());
    }

    @Test
    void username_field_accepts_text() {
        openEditProfileModal();

        WebElement el = driver.findElement(usernameInput);
        el.clear();
        stepPause();
        el.sendKeys("temp_user_test");
        stepPause();

        assertTrue(el.getAttribute("value").contains("temp_user_test"));
    }

    @Test
    void first_and_last_name_accept_text() {
        openEditProfileModal();

        WebElement first = driver.findElement(firstNameInput);
        first.clear();
        stepPause();
        first.sendKeys("Temp");
        stepPause();

        WebElement last = driver.findElement(lastNameInput);
        last.clear();
        stepPause();
        last.sendKeys("User");
        stepPause();

        assertTrue(first.getAttribute("value").contains("Temp"));
        assertTrue(last.getAttribute("value").contains("User"));
    }

    @Test
    void description_accepts_text() {
        openEditProfileModal();

        WebElement desc = driver.findElement(descriptionBox);
        desc.click();
        stepPause();
        desc.sendKeys("Temporary bio for testing (not saved).");
        stepPause();

        assertTrue(desc.getText().toLowerCase().contains("temporary"));
    }

    @Test
    void links_modal_open_addlink_visible_and_close() {
        openEditProfileModal();

        wait.until(ExpectedConditions.elementToBeClickable(showLinksButton)).click();
        stepPause();

        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(addLinkButton)).isDisplayed());

        wait.until(ExpectedConditions.elementToBeClickable(closeLinksWindowButton)).click();
        stepPause();

        // after close, addLink button ll disappear
        assertTrue(driver.findElements(addLinkButton).isEmpty());
    }
}
