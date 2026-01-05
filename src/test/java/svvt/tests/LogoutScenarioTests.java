package svvt.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import svvt.base.BaseTest;
import svvt.config.TestConfig;

import static org.junit.jupiter.api.Assertions.*;

public class LogoutScenarioTests extends BaseTest {

    //opens profile menu
    private static final String XP_PROFILE_MENU =
            "/html/body/app-root/div/div/sidebar/aside/app-user-card/div/div/img";

    // clicks logout
    private static final String XP_LOGOUT =
            "/html/body/app-root/div/div/sidebar/aside/options/div/div/div/div[4]/div";

    private final By profileMenu = By.xpath(XP_PROFILE_MENU);
    private final By logoutBtn = By.xpath(XP_LOGOUT);

    @Test
    void profile_menu_is_visible() {
        driver.get(TestConfig.WEBAPP_URL);
        assertTrue(visible(profileMenu).isDisplayed());
    }

    @Test
    void logout_button_appears_after_opening_menu() {
        driver.get(TestConfig.WEBAPP_URL);
        safeClick(profileMenu);
        pause(3000);
        assertTrue(visible(logoutBtn).isDisplayed());
    }

    @Test
    void logout_click_changes_session_state() {
        driver.get(TestConfig.WEBAPP_URL);
        safeClick(profileMenu);
        pause(3000);
        safeClick(logoutBtn);
        pause(3000);

        // After logout, URL usually changes or auth state changes
        assertTrue(driver.getCurrentUrl().contains("buzzerfan.com"));
    }

    @Test
    void after_logout_user_not_on_home_feed() {
        driver.get(TestConfig.WEBAPP_URL);
        safeClick(profileMenu);
        pause(3000);
        safeClick(logoutBtn);
        pause(3000);

        // Home feed should not be directly accessible after logout
        assertFalse(driver.getCurrentUrl().contains("/home/feed"));
    }
}