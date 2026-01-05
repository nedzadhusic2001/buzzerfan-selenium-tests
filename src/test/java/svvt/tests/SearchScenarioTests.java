package svvt.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import svvt.base.BaseTest;
import svvt.config.TestConfig;

import static org.junit.jupiter.api.Assertions.*;

public class SearchScenarioTests extends BaseTest {

    // LOCATORS
    private static final String XP_SEARCH_INPUT =
            "/html/body/app-root/div/div/app-right-sidebar/div/div[1]/div[1]/input";

    private final By searchInput = By.xpath(XP_SEARCH_INPUT);

    @Test
    void search_input_is_visible() {
        driver.get(TestConfig.WEBAPP_URL);
        assertTrue(visible(searchInput).isDisplayed());
    }

    @Test
    void search_can_type_text() {
        driver.get(TestConfig.WEBAPP_URL);
        type(searchInput, "sport");
        pause(1200);
        assertTrue(driver.findElement(searchInput).getAttribute("value").length() > 0);
    }

    @Test
    void search_clear_text() {
        driver.get(TestConfig.WEBAPP_URL);
        type(searchInput, "nba");
        pause(800);
        type(searchInput, "");
        pause(800);
        assertEquals("", driver.findElement(searchInput).getAttribute("value"));
    }

    @Test
    void search_special_characters_do_not_crash() {
        driver.get(TestConfig.WEBAPP_URL);
        type(searchInput, "@@@###");
        pause(1200);
        assertDoesNotThrow(() -> driver.findElement(searchInput));
    }
}
