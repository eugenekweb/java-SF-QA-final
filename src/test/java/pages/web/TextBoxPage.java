package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

public class TextBoxPage {

    private final WebDriver driver;

    private final By fullNameInput = By.id("userName");
    private final By emailInput = By.id("userEmail");
    private final By currentAddressInput = By.id("currentAddress");
    private final By permanentAddressInput = By.id("permanentAddress");
    private final By submitButton = By.id("submit");

    private final By outputName = By.id("name");
    private final By outputEmail = By.id("email");
    private final By outputAddress = By.id("output");

    public TextBoxPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillForm(String fullName, String email, String currentAddress, String permanentAddress) {
        WaitUtils.waitForVisible(driver, fullNameInput).clear();
        driver.findElement(fullNameInput).sendKeys(fullName);

        driver.findElement(emailInput).clear();
        driver.findElement(emailInput).sendKeys(email);

        driver.findElement(currentAddressInput).clear();
        driver.findElement(currentAddressInput).sendKeys(currentAddress);

        driver.findElement(permanentAddressInput).clear();
        driver.findElement(permanentAddressInput).sendKeys(permanentAddress);
    }

    public void submit() {
        WaitUtils.waitForClickable(driver, submitButton).click();
    }

    public String getOutputName() {
        return getTextSafe(outputName);
    }

    public String getOutputEmail() {
        return getTextSafe(outputEmail);
    }

    public String getOutputBlockText() {
        return getTextSafe(outputAddress);
    }

    private String getTextSafe(By locator) {
        WebElement element = WaitUtils.waitForVisible(driver, locator);
        return element.getText();
    }
}


