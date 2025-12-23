package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;

public class PracticeFormPage {

    private final WebDriver driver;

    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By emailInput = By.id("userEmail");
    private final By mobileInput = By.id("userNumber");
    private final By maleGenderRadio = By.xpath("//label[@for='gender-radio-1']");
    private final By submitButton = By.id("submit");

    private final By modalTitle = By.id("example-modal-sizes-title-lg");
    private final By submittedStudentNameCell = By.xpath("//td[text()='Student Name']/following-sibling::td");

    public PracticeFormPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillRequiredFields(String firstName, String lastName, String email, String mobile) {
        WaitUtils.waitForVisible(driver, firstNameInput).clear();
        driver.findElement(firstNameInput).sendKeys(firstName);

        driver.findElement(lastNameInput).clear();
        driver.findElement(lastNameInput).sendKeys(lastName);

        driver.findElement(emailInput).clear();
        driver.findElement(emailInput).sendKeys(email);

        WebElement gender = WaitUtils.waitForClickable(driver, maleGenderRadio);
        gender.click();

        driver.findElement(mobileInput).clear();
        driver.findElement(mobileInput).sendKeys(mobile);
    }

    public void clearFirstName() {
        driver.findElement(firstNameInput).clear();
    }

    public void submitForm() {
        WaitUtils.waitForClickable(driver, submitButton).click();
    }

    public String getModalTitle() {
        return WaitUtils.waitForVisible(driver, modalTitle).getText();
    }

    public String getSubmittedStudentName() {
        return WaitUtils.waitForVisible(driver, submittedStudentNameCell).getText();
    }

    /**
     * Проверяет, появилось ли модальное окно в течение короткого таймаута.
     * Используется в негативных сценариях (не должно появляться).
     */
    public boolean isModalDisplayedWithinShortTimeout() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(modalTitle));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}



