package svvt.tests;

import org.junit.jupiter.api.Test;
import svvt.base.BaseTest;
import svvt.config.TestConfig;

import static org.junit.jupiter.api.Assertions.*;

public class SecurityHttpsTests extends BaseTest {

    @Test void landing_uses_https() {
        driver.get(TestConfig.LANDING_URL);
        assertTrue(driver.getCurrentUrl().startsWith("https://"));
    }

    @Test void webapp_uses_https() {
        driver.get(TestConfig.WEBAPP_URL);
        assertTrue(driver.getCurrentUrl().startsWith("https://"));
    }

    @Test void http_redirects_to_https_landing() {
        driver.get("http://buzzerfan.com");
        pause(800);
        assertTrue(driver.getCurrentUrl().startsWith("https://"));
    }

    @Test void http_redirects_to_https_webapp() {
        driver.get("http://app.buzzerfan.com");
        pause(800);
        assertTrue(driver.getCurrentUrl().startsWith("https://"));
    }
}
