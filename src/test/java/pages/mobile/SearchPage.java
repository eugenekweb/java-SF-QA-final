package pages.mobile;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import utils.MobileWaitUtils;
import utils.PopupHandler;

public class SearchPage {

    private final AndroidDriver driver;

    private final By searchInput = AppiumBy.id("org.wikipedia.alpha:id/search_src_text");
    private final By resultTitles = AppiumBy.id("org.wikipedia.alpha:id/page_list_item_title");

    public SearchPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void typeSearchQuery(String query) {
        PopupHandler.closeAllPopupsIfPresent(driver);
        WebElement input = MobileWaitUtils.waitForVisible(driver, searchInput);
        input.clear();
        input.sendKeys(query);
        waitForSearchResults();
        PopupHandler.closeAllPopupsIfPresent(driver);
    }
    
    private void waitForSearchResults() {
        try {
            MobileWaitUtils.waitForVisible(driver, resultTitles);
        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("[INFO] Search results not found or still loading...");
        }
    }

    public ArticlePage openFirstResult() {
        PopupHandler.closeAllPopupsIfPresent(driver);
        WebElement first = MobileWaitUtils.waitForVisible(driver, resultTitles);
        first.click();
        return new ArticlePage(driver);
    }

    public ArticlePage openResultWithTitle(String title) {
        PopupHandler.closeAllPopupsIfPresent(driver);
        List<WebElement> results = MobileWaitUtils.waitForAllVisible(driver, resultTitles);
        for (WebElement result : results) {
            if (result.getText().equalsIgnoreCase(title)) {
                result.click();
                return new ArticlePage(driver);
            }
        }
        return openFirstResult();
    }
}



