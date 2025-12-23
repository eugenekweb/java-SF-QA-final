package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class HomePage {

    private final WebDriver driver;

    private final By elementsCard = By.xpath("//h5[text()='Elements']/ancestor::div[contains(@class,'top-card')]");
    private final By formsCard = By.xpath("//h5[text()='Forms']/ancestor::div[contains(@class,'top-card')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public ElementsPage openElementsSection() {
        WaitUtils.waitForClickable(driver, elementsCard).click();
        return new ElementsPage(driver);
    }

    public FormsPage openFormsSection() {
        WaitUtils.waitForClickable(driver, formsCard).click();
        return new FormsPage(driver);
    }
}


