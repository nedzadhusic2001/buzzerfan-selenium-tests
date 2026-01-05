package svvt.tests;

import org.junit.jupiter.api.Test;
import svvt.base.BaseTest;
import svvt.config.TestConfig;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class AuthEntryTests extends BaseTest {

    @Test
    void webapp_url_is_https() {
        driver.get(TestConfig.WEBAPP_URL);
        pause(1200);
        assertTrue(driver.getCurrentUrl().startsWith("https://"));
    }

    @Test
    void visiting_webapp_keeps_app_domain() {
        driver.get(TestConfig.WEBAPP_URL);
        pause(1200);
        assertTrue(driver.getCurrentUrl().contains("app.buzzerfan.com"));
    }

    @Test
    void logged_out_user_is_redirected_to_login_or_sees_login_ui() {
        driver.get(TestConfig.WEBAPP_URL);
        pause(1500);

        String url = driver.getCurrentUrl().toLowerCase();
        String page = driver.getPageSource().toLowerCase();

        assertTrue(url.contains("login") || page.contains("login") || page.contains("sign in"));
    }

    @Test
    void http_should_redirect_to_https() {
        driver.get("http://app.buzzerfan.com/home/reels");
        pause(1500);
        assertTrue(driver.getCurrentUrl().startsWith("https://"));
    }
}
