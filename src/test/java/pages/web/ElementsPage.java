package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class ElementsPage {

    private final WebDriver driver;

    private final By textBoxMenuItem = By.xpath("//span[text()='Text Box']");
    private final By checkBoxMenuItem = By.xpath("//span[text()='Check Box']");
    private final By webTablesMenuItem = By.xpath("//span[text()='Web Tables']");

    public ElementsPage(WebDriver driver) {
        this.driver = driver;
    }

    public TextBoxPage openTextBoxPage() {
        WaitUtils.waitForClickable(driver, textBoxMenuItem).click();
        return new TextBoxPage(driver);
    }

    public CheckBoxPage openCheckBoxPage() {
        WaitUtils.waitForClickable(driver, checkBoxMenuItem).click();
        return new CheckBoxPage(driver);
    }

    public WebTablesPage openWebTablesPage() {
        WaitUtils.waitForClickable(driver, webTablesMenuItem).click();
        return new WebTablesPage(driver);
    }
}


