package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class FormsPage {

    private final WebDriver driver;

    private final By practiceFormMenuItem = By.xpath("//span[text()='Practice Form']");

    public FormsPage(WebDriver driver) {
        this.driver = driver;
    }

    public PracticeFormPage openPracticeFormPage() {
        WaitUtils.waitForClickable(driver, practiceFormMenuItem).click();
        return new PracticeFormPage(driver);
    }
}


