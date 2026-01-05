package svvt.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import svvt.base.BaseTest;
import svvt.config.TestConfig;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SessionScenarioTests extends BaseTest {

    private static final By PROFILE_ICON = By.xpath(
            "/html/body/app-root/div/div/sidebar/aside/app-user-card/div/div/img"
    );

    private static final By LOGOUT_BUTTON = By.xpath(
            "/html/body/app-root/div/div/sidebar/aside/options/div/div/div/div[4]/div"
    );

    private static final By LOGOUT_CONFIRM_BUTTON = By.xpath(
            "//*[@id='mat-mdc-dialog-2']/div/div/app-confirm-dialog/div/button[1]"
    );


    @Test
    void logged_in_user_can_see_profile_icon() {
        driver.get(TestConfig.WEBAPP_URL);
        pause(1500);

        assertTrue(
                visible(PROFILE_ICON).isDisplayed(),
                "Profile icon should be visible for logged-in user"
        );
    }

    @Test
    void user_can_open_profile_menu() {
        driver.get(TestConfig.WEBAPP_URL);
        pause(1500);

        safeClick(PROFILE_ICON);
        pause(1200);

        assertTrue(
                visible(LOGOUT_BUTTON).isDisplayed(),
                "Logout option should be visible after opening profile menu"
        );
    }

    @Test
    void logout_requires_confirmation_dialog() {
        driver.get(TestConfig.WEBAPP_URL);
        pause(1500);

        safeClick(PROFILE_ICON);
        pause(800);

        safeClick(LOGOUT_BUTTON);
        pause(800);

        assertTrue(
                visible(LOGOUT_CONFIRM_BUTTON).isDisplayed(),
                "Logout confirmation dialog should appear"
        );
    }

    @Test
    void logout_redirects_user_to_login_state() {
        driver.get(TestConfig.WEBAPP_URL);
        pause(1500);

        safeClick(PROFILE_ICON);
        pause(800);

        safeClick(LOGOUT_BUTTON);
        pause(800);

        safeClick(LOGOUT_CONFIRM_BUTTON);
        pause(1500);

        assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("login")
                        || driver.getPageSource().toLowerCase().contains("sign"),
                "User should be logged out and redirected to login state"
        );
    }
}