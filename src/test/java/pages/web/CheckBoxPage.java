package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class CheckBoxPage {

    private final WebDriver driver;

    private final By expandAllButton = By.cssSelector("button[title='Expand all']");
    private final By desktopCheckbox = By.xpath("//span[@class='rct-title' and text()='Desktop']");
    private final By resultSection = By.id("result");

    public CheckBoxPage(WebDriver driver) {
        this.driver = driver;
    }

    public void expandAll() {
        WaitUtils.waitForClickable(driver, expandAllButton).click();
    }

    public void selectDesktop() {
        WaitUtils.waitForClickable(driver, desktopCheckbox).click();
    }

    public String getResultText() {
        return WaitUtils.waitForVisible(driver, resultSection).getText();
    }
}


