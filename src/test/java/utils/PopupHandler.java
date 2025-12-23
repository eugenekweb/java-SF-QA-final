package utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

/**
 * Утилитный класс для обработки рекламных окон и модальных окон в Wikipedia мобильном приложении.
 * Содержит общую логику для закрытия:
 * - Рекламного экрана "Year in Review"
 * - Модального окна "Introducing Wikipedia games"
 */
public class PopupHandler {

    private PopupHandler() {
    }

    private static final By YEAR_IN_REVIEW_CLOSE_XPATH = AppiumBy.xpath(
            "//androidx.compose.ui.platform.ComposeView/android.view.View/android.view.View/android.view.View[1]/android.view.View/android.view.View[1]/android.widget.Button"
    );
    private static final By YEAR_IN_REVIEW_CLOSE_ID1 = AppiumBy.id("org.wikipedia.alpha:id/close_button");
    private static final By YEAR_IN_REVIEW_CLOSE_ID2 = AppiumBy.id("org.wikipedia.alpha:id/closeButton");

    private static final By GAMES_MODAL_CONTAINER = AppiumBy.id("org.wikipedia.alpha:id/container");
    private static final By GAMES_MODAL_CLOSE_XPATH = AppiumBy.xpath("//android.widget.ImageView[@content-desc=\"Close\"]");
    private static final By GAMES_MODAL_CLOSE_ID = AppiumBy.id("org.wikipedia.alpha:id/closeButton");
    private static final By GAMES_MODAL_CLOSE_ACCESSIBILITY = AppiumBy.accessibilityId("Close");

    /**
     * Закрывает рекламный экран "Year in Review", если он появился.
     * Если рекламы нет — метод просто ничего не делает.
     *
     * @param driver экземпляр AndroidDriver
     */
    public static void closeYearInReviewIfPresent(AndroidDriver driver) {
        waitShort();
        
        if (!driver.findElements(YEAR_IN_REVIEW_CLOSE_XPATH).isEmpty()) {
            driver.findElement(YEAR_IN_REVIEW_CLOSE_XPATH).click();
            System.out.println("[INFO] 'Year in Review' advertisement closed (using XPath).");
            waitShort();
        } else if (!driver.findElements(YEAR_IN_REVIEW_CLOSE_ID1).isEmpty()) {
            driver.findElement(YEAR_IN_REVIEW_CLOSE_ID1).click();
            System.out.println("[INFO] 'Year in Review' advertisement closed (using close_button ID).");
            waitShort();
        } else if (!driver.findElements(YEAR_IN_REVIEW_CLOSE_ID2).isEmpty()) {
            driver.findElement(YEAR_IN_REVIEW_CLOSE_ID2).click();
            System.out.println("[INFO] 'Year in Review' advertisement closed (using closeButton ID).");
            waitShort();
        }
    }

    /**
     * Закрывает модальное окно "Introducing Wikipedia games", если оно появилось.
     * Если окна нет — метод просто ничего не делает.
     * Использует небольшую задержку перед проверкой, чтобы дать окну время появиться.
     *
     * @param driver экземпляр AndroidDriver
     */
    public static void closeGamesModalIfPresent(AndroidDriver driver) {
        waitShort();
        
        for (int attempt = 0; attempt < 3; attempt++) {
            if (!driver.findElements(GAMES_MODAL_CONTAINER).isEmpty()) {
                System.out.println("[INFO] 'Wikipedia games' modal detected (attempt " + (attempt + 1) + "), closing...");
                
                if (!driver.findElements(GAMES_MODAL_CLOSE_XPATH).isEmpty()) {
                    driver.findElement(GAMES_MODAL_CLOSE_XPATH).click();
                    System.out.println("[INFO] 'Wikipedia games' modal closed (using XPath).");
                    waitShort();
                    return;
                } else if (!driver.findElements(GAMES_MODAL_CLOSE_ID).isEmpty()) {
                    driver.findElement(GAMES_MODAL_CLOSE_ID).click();
                    System.out.println("[INFO] 'Wikipedia games' modal closed (using ID).");
                    waitShort();
                    return;
                } else if (!driver.findElements(GAMES_MODAL_CLOSE_ACCESSIBILITY).isEmpty()) {
                    driver.findElement(GAMES_MODAL_CLOSE_ACCESSIBILITY).click();
                    System.out.println("[INFO] 'Wikipedia games' modal closed (using accessibility ID).");
                    waitShort();
                    return;
                } else {
                    System.out.println("[WARN] 'Wikipedia games' modal container found, but close button not found.");
                    waitShort();
                }
            } else {
                if (attempt < 2) {
                    waitShort();
                }
            }
        }
    }

    public static void closeAllPopupsIfPresent(AndroidDriver driver) {
        closeYearInReviewIfPresent(driver);
        closeGamesModalIfPresent(driver);
    }

    private static void waitShort() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

