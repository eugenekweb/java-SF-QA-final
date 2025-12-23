package pages.mobile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import utils.MobileWaitUtils;
import utils.PopupHandler;

public class ArticlePage {

    private final AndroidDriver driver;

    private final By title = AppiumBy.xpath(
            "(//android.widget.TextView[@package='org.wikipedia.alpha'])[1]");
    private final By titleAlternativeId = AppiumBy.id("org.wikipedia.alpha:id/view_page_title_text");
    private final By titleAlternativeUiAutomator = AppiumBy.androidUIAutomator(
            "new UiSelector().className(\"android.widget.TextView\").instance(0)");

    public ArticlePage(AndroidDriver driver) {
        this.driver = driver;
        PopupHandler.closeGamesModalIfPresent(driver);
    }

    public String getTitleText() {
        try {
            WebElement titleElement = MobileWaitUtils.waitForVisible(driver, title);
            return titleElement.getText();
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("[WARN] Timeout while waiting for article title. Checking for modal window...");
            PopupHandler.closeGamesModalIfPresent(driver);
            
            try {
                WebElement titleElement = MobileWaitUtils.waitForVisible(driver, title);
                return titleElement.getText();
            } catch (org.openqa.selenium.TimeoutException e2) {
                System.out.println("[WARN] Primary XPath title locator failed, trying alternatives...");
                try {
                    WebElement altElement = driver.findElement(titleAlternativeId);
                    if (altElement.isDisplayed() && !altElement.getText().isEmpty()) {
                        String text = altElement.getText();
                        System.out.println("[INFO] Title found using ID alternative: " + text);
                        return text;
                    }
                } catch (Exception ex) {
                    System.out.println("[DEBUG] ID alternative failed: " + ex.getMessage());
                }
                try {
                    WebElement altElement = driver.findElement(titleAlternativeUiAutomator);
                    if (altElement.isDisplayed() && !altElement.getText().isEmpty()) {
                        String text = altElement.getText();
                        System.out.println("[INFO] Title found using UiAutomator alternative: " + text);
                        return text;
                    }
                } catch (Exception ex) {
                    System.out.println("[DEBUG] UiAutomator alternative failed: " + ex.getMessage());
                }
                throw new RuntimeException("Не удалось найти заголовок статьи ни одним из способов. " +
                        "Проверьте, что статья открыта и модальные окна закрыты.", e2);
            }
        }
    }

    public WebElement scrollToText(String text) {
        PopupHandler.closeGamesModalIfPresent(driver);
        
        try {
            return driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                            "new UiSelector().textContains(\"" + text + "\"))"
            ));
        } catch (org.openqa.selenium.NoSuchElementException e) {
            PopupHandler.closeGamesModalIfPresent(driver);
            return driver.findElement(AppiumBy.androidUIAutomator(
                    "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(" +
                            "new UiSelector().textContains(\"" + text + "\"))"
            ));
        }
    }
}



