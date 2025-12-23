package pages.mobile;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import utils.PopupHandler;

/**
 * Страница(и) онбординга Wikipedia, которые могут появиться при первом запуске.
 * Логика построена максимально безопасно: если элементов нет, тесты не падают.
 */
public class OnboardingPage {

    private final AndroidDriver driver;

    private final By skipButton = AppiumBy.id("org.wikipedia.alpha:id/fragment_onboarding_skip_button");
    private final By forwardButton = AppiumBy.id("org.wikipedia.alpha:id/fragment_onboarding_forward_button");
    private final By getStartedButton = AppiumBy.id("org.wikipedia.alpha:id/fragment_onboarding_done_button");

    public OnboardingPage(AndroidDriver driver) {
        this.driver = driver;
    }

    /**
     * Пытается пропустить онбординг и закрыть возможные рекламные экраны, если они есть.
     * Если экранов нет — метод просто ничего не делает.
     * Обрабатывает последовательно: онбординг → реклама "Year in Review".
     */
    public void skipIfPresent() {
        var skipButtons = driver.findElements(skipButton);
        if (!skipButtons.isEmpty()) {
            try {
                skipButtons.get(0).click();
                System.out.println("[INFO] Initial onboarding skipped.");
                waitShort();
            } catch (org.openqa.selenium.NoSuchElementException | org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("[INFO] Skip button became unavailable: " + e.getMessage());
            }
        } else {
            System.out.println("[INFO] Initial onboarding skip button not present.");
        }

        for (int i = 0; i < 3; i++) {
            var forwardButtons = driver.findElements(forwardButton);
            if (!forwardButtons.isEmpty()) {
                try {
                    forwardButtons.get(0).click();
                    System.out.println("[INFO] Onboarding forward button clicked.");
                    waitShort();
                } catch (org.openqa.selenium.NoSuchElementException | org.openqa.selenium.StaleElementReferenceException e) {
                    System.out.println("[INFO] Forward button became unavailable: " + e.getMessage());
                    break;
                }
            } else {
                break;
            }
        }

        var getStartedButtons = driver.findElements(getStartedButton);
        if (!getStartedButtons.isEmpty()) {
            try {
                getStartedButtons.get(0).click();
                System.out.println("[INFO] Onboarding 'Get started' button clicked.");
                waitShort();
            } catch (org.openqa.selenium.NoSuchElementException | org.openqa.selenium.StaleElementReferenceException e) {
                System.out.println("[INFO] 'Get started' button became unavailable: " + e.getMessage());
            }
        } else {
            System.out.println("[INFO] Onboarding 'Get started' button not present.");
        }
    }

    public void closeYearInReviewIfPresent() {
        PopupHandler.closeYearInReviewIfPresent(driver);
    }

    private void waitShort() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}


