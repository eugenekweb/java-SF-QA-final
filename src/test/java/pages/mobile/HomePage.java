package pages.mobile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import utils.MobileWaitUtils;
import utils.PopupHandler;

public class HomePage {

    private final AndroidDriver driver;

    private final By searchContainer = AppiumBy.id("org.wikipedia.alpha:id/search_container");

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
    }

    public SearchPage openSearch() {
        PopupHandler.closeAllPopupsIfPresent(driver);
        WebElement search = MobileWaitUtils.waitForClickable(driver, searchContainer);
        search.click();
        PopupHandler.closeAllPopupsIfPresent(driver);
        return new SearchPage(driver);
    }
}



