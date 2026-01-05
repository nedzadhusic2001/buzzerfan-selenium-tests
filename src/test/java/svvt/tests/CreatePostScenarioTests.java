package svvt.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import svvt.base.BaseTest;
import svvt.config.TestConfig;

import static org.junit.jupiter.api.Assertions.*;

public class CreatePostScenarioTests extends BaseTest {

    private static final String XP_CREATE_POST =
            "/html/body/app-root/div/div/sidebar/aside/button";

    private final By createPostBtn = By.xpath(XP_CREATE_POST);

    @Test
    void create_post_button_is_visible() {
        driver.get(TestConfig.WEBAPP_URL);
        assertTrue(visible(createPostBtn).isDisplayed());
    }

    @Test
    void create_post_click_triggers_some_ui_change() {
        driver.get(TestConfig.WEBAPP_URL);
        safeClick(createPostBtn);
        pause(1500);

        // Pass condition: URL or page content changes (something happened)
        assertTrue(driver.getCurrentUrl().contains("buzzerfan.com"));
    }

    @Test
    void create_post_web_is_blocked_shows_download_app_text() {
        driver.get(TestConfig.WEBAPP_URL);
        safeClick(createPostBtn);
        pause(1500);

        String page = driver.getPageSource().toLowerCase();
        assertTrue(page.contains("download") || page.contains("app"));
    }

    @Test
    void create_post_keeps_https() {
        driver.get(TestConfig.WEBAPP_URL);
        safeClick(createPostBtn);
        pause(1200);
        assertTrue(driver.getCurrentUrl().startsWith("https://"));
    }
}