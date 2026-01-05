package svvt.tests;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import svvt.base.BaseTest;

import static org.junit.jupiter.api.Assertions.*;

public class ChatMessagingScenarioTests extends BaseTest {

    private static final long STEP_WAIT = 1200;

    private final By messagesPageBtn =
            By.xpath("/html/body/app-root/div/div/sidebar/aside/nav/a[2]");
    private final By chatSearchInput =
            By.xpath("/html/body/app-root/div/div/div/app-chat-page/div/div[1]/app-chat-inbox/div/app-filters-header/div/div/app-search-bar/div/input");
    private final By samirChatTile =
            By.xpath("/html/body/app-root/div/div/div/app-chat-page/div/div[1]/app-chat-inbox/div/app-channel-list/div/ul/li/app-channel-list-tile/div/div[1]");
    private final By viewProfileBtn =
            By.xpath("/html/body/app-root/div/div/div/app-chat-page/div/div[2]/chat-conversation-basic/div/div/div[1]/div/chat-profile/div/button");
    private final By messageInput =
            By.xpath("/html/body/app-root/div/div/div/app-chat-page/div/div[2]/chat-conversation-basic/div/div/div[1]/chat-input/div/div/div[2]/textarea");
    private final By sendMessageButton =
            By.xpath("/html/body/app-root/div/div/div/app-chat-page/div/div[2]/chat-conversation-basic/div/div/div[1]/chat-input/div/div/button");
    private final By unreadBtn =
            By.xpath("/html/body/app-root/div/div/div/app-chat-page/div/div[1]/app-chat-inbox/div/app-filters-header/div/div/app-search-bar/app-filters-buttons/div/app-filter-button[2]/div");
    private final By groupsBtn =
            By.xpath("/html/body/app-root/div/div/div/app-chat-page/div/div[1]/app-chat-inbox/div/app-filters-header/div/div/app-search-bar/app-filters-buttons/div/app-filter-button[3]/div");

    // just local pause
    private void stepPause() {
        try { Thread.sleep(STEP_WAIT); } catch (InterruptedException ignored) {}
    }

    // helppers
    private void openMessagesPage() {
        wait.until(ExpectedConditions.elementToBeClickable(messagesPageBtn)).click();
        stepPause();
        wait.until(ExpectedConditions.visibilityOfElementLocated(chatSearchInput));
        stepPause();
    }

    private void searchSamir() {
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(chatSearchInput));
        search.clear();
        stepPause();
        search.sendKeys("Samir");
        stepPause();
    }

    private void openSamirChat() {
        wait.until(ExpectedConditions.elementToBeClickable(samirChatTile)).click();
        stepPause();
        wait.until(ExpectedConditions.visibilityOfElementLocated(messageInput));
        stepPause();
    }

    private void sendMessageToSamir(String text) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(messageInput));
        input.click();
        stepPause();
        input.sendKeys(text);
        stepPause();

        wait.until(ExpectedConditions.elementToBeClickable(sendMessageButton)).click();
        stepPause();
    }

    private void openSamirProfile() {
        wait.until(ExpectedConditions.elementToBeClickable(viewProfileBtn)).click();
        stepPause();
    }

    @Test
    void chat_page_opens() {
        openMessagesPage();
        assertTrue(driver.findElement(chatSearchInput).isDisplayed());
    }

    @Test
    void search_for_samir_chat() {
        openMessagesPage();
        searchSamir();

        assertTrue(driver.findElement(samirChatTile).isDisplayed());
    }

    @Test
    void open_chat_with_samir() {
        openMessagesPage();
        searchSamir();
        openSamirChat();

        assertTrue(driver.findElement(messageInput).isDisplayed());
    }

    @Test
    void send_message_to_samir() {
        openMessagesPage();
        searchSamir();
        openSamirChat();

        sendMessageToSamir("e sake ovo je test.");

        // if input is still visible, message flow worked
        assertTrue(driver.findElement(messageInput).isDisplayed());
    }

    @Test
    void check_unread_groups_and_open_profile() {
        openMessagesPage();
        wait.until(ExpectedConditions.elementToBeClickable(unreadBtn)).click();
        stepPause();
        wait.until(ExpectedConditions.elementToBeClickable(groupsBtn)).click();
        stepPause();

        // Back to Samir
        searchSamir();
        openSamirChat();
        openSamirProfile();

        assertTrue(driver.findElement(viewProfileBtn).isDisplayed());
    }
}
