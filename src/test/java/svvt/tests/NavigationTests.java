package svvt.tests;

import org.junit.jupiter.api.Test;
import svvt.base.BaseTest;
import svvt.config.TestConfig;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class NavigationTests extends BaseTest {

    @Test
    void opening_webapp_should_land_on_login_or_feed() {
        driver.get(TestConfig.WEBAPP_URL);
        pause(1200);

        String url = driver.getCurrentUrl().toLowerCase();
        assertTrue(url.contains("app.buzzerfan.com"));
    }

    @Test
    void refresh_should_not_break_page() {
        driver.get(TestConfig.WEBAPP_URL);
        pause(1200);

        driver.navigate().refresh();
        pause(1200);

        assertTrue(driver.getCurrentUrl().contains("app.buzzerfan.com"));
    }

    @Test
    void back_forward_navigation_should_work() {
        driver.get(TestConfig.LANDING_URL);
        pause(800);

        driver.get(TestConfig.WEBAPP_URL);
        pause(1200);

        driver.navigate().back();
        pause(800);
        assertTrue(driver.getCurrentUrl().contains("buzzerfan.com"));

        driver.navigate().forward();
        pause(800);
        assertTrue(driver.getCurrentUrl().contains("app.buzzerfan.com"));
    }

    @Test
    void page_title_should_exist() {
        driver.get(TestConfig.WEBAPP_URL);
        pause(1200);

        assertTrue(driver.getTitle() != null);
    }
}
