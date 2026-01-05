package svvt.smoke;

import org.junit.jupiter.api.Test;
import svvt.base.BaseTest;
import svvt.config.TestConfig;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class BuzzerfanSmokeTest extends BaseTest {

    @Test
    void openLandingAndReachWebAppOrLogin() {
        driver.get(TestConfig.LANDING_URL);
        pause(1000);

        driver.get(TestConfig.WEBAPP_URL);
        pause(1500);

        String url = driver.getCurrentUrl();

        // Must be HTTPS
        assertTrue(url.startsWith("https://"));

        // Must be on buzzerfan app domain
        assertTrue(url.contains("app.buzzerfan.com"));
    }
}
