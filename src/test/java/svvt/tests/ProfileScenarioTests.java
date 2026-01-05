package svvt.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import svvt.base.BaseTest;

import static org.junit.jupiter.api.Assertions.*;

public class ProfileScenarioTests extends BaseTest {

    private static final long STEP_WAIT = 1200;

    private final By profileCardButton =
            By.xpath("/html/body/app-root/div/div/sidebar/aside/app-user-card/div/div");
    private final By videosTab =
            By.xpath("/html/body/app-root/div/div/div/app-profile/div/app-profile-content/div/app-profile-tab-bar/div/div[3]");
    private final By mentionedTab =
            By.xpath("/html/body/app-root/div/div/div/app-profile/div/app-profile-content/div/app-profile-tab-bar/div/div[4]");
    private final By profileMenuButton =
            By.xpath("/html/body/app-root/div/div/div/app-profile/div/div/div[2]/app-profile-menu/div");
    private final By shareOptionButton =
            By.xpath("/html/body/app-root/div/div/div/app-profile/div/div/div[2]/app-profile-menu/div/div/div[1]");
    private final By copyLinkButton =
            By.xpath("//*[@id='mat-mdc-dialog-0']/div/div/app-share-video/div/div[1]/div[5]/div");

    // ofc hellpers
    private void stepPause() {
        try { Thread.sleep(STEP_WAIT); } catch (InterruptedException ignored) {}
    }

    private void openProfile() {
        wait.until(ExpectedConditions.elementToBeClickable(profileCardButton)).click();
        stepPause();
    }

    @Test
    void profile_page_opens() {
        openProfile();
        assertTrue(driver.findElement(profileMenuButton).isDisplayed());
    }

    @Test
    void open_videos_tab() {
        openProfile();
        wait.until(ExpectedConditions.elementToBeClickable(videosTab)).click();
        stepPause();

        assertTrue(driver.findElement(videosTab).isDisplayed());
    }

    @Test
    void open_mentioned_tab() {
        openProfile();
        wait.until(ExpectedConditions.elementToBeClickable(mentionedTab)).click();
        stepPause();

        assertTrue(driver.findElement(mentionedTab).isDisplayed());
    }

    @Test
    void open_profile_menu() {
        openProfile();
        wait.until(ExpectedConditions.elementToBeClickable(profileMenuButton)).click();
        stepPause();

        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(shareOptionButton)).isDisplayed());
    }

    @Test
    void share_profile_and_copy_link() {
        openProfile();

        wait.until(ExpectedConditions.elementToBeClickable(profileMenuButton)).click();
        stepPause();

        wait.until(ExpectedConditions.elementToBeClickable(shareOptionButton)).click();
        stepPause();

        wait.until(ExpectedConditions.elementToBeClickable(copyLinkButton)).click();
        stepPause();

        // If we reached here without exception, copy action executed
        assertTrue(true);
    }
}
