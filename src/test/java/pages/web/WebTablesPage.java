package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.WaitUtils;

import java.util.List;

public class WebTablesPage {

    private final WebDriver driver;

    private final By addButton = By.id("addNewRecordButton");
    private final By firstNameInput = By.id("firstName");
    private final By lastNameInput = By.id("lastName");
    private final By emailInput = By.id("userEmail");
    private final By ageInput = By.id("age");
    private final By salaryInput = By.id("salary");
    private final By departmentInput = By.id("department");
    private final By submitButton = By.id("submit");

    private final By tableRows = By.cssSelector(".rt-tbody .rt-tr-group");

    public WebTablesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openAddRecordForm() {
        WaitUtils.waitForClickable(driver, addButton).click();
    }

    public void fillNewRecord(String firstName, String lastName, String email,
                              String age, String salary, String department) {
        WaitUtils.waitForVisible(driver, firstNameInput).clear();
        driver.findElement(firstNameInput).sendKeys(firstName);

        driver.findElement(lastNameInput).clear();
        driver.findElement(lastNameInput).sendKeys(lastName);

        driver.findElement(emailInput).clear();
        driver.findElement(emailInput).sendKeys(email);

        driver.findElement(ageInput).clear();
        driver.findElement(ageInput).sendKeys(age);

        driver.findElement(salaryInput).clear();
        driver.findElement(salaryInput).sendKeys(salary);

        driver.findElement(departmentInput).clear();
        driver.findElement(departmentInput).sendKeys(department);
    }

    public void submitNewRecord() {
        WaitUtils.waitForClickable(driver, submitButton).click();
    }

    public boolean isEmailPresentInTable(String email) {
        List<WebElement> rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            if (row.getText().contains(email)) {
                return true;
            }
        }
        return false;
    }
}


