package tests.web;

import config.ConfigReader;
import drivers.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public abstract class BaseWebTest {

    protected WebDriver driver;
    protected String baseUrl;

    @BeforeClass
    public void setUpClass() {
        driver = WebDriverFactory.createWebDriver();
        baseUrl = ConfigReader.get("web.baseUrl");
        driver.get(baseUrl);
    }

    @BeforeMethod
    public void setUpMethod() {
        // Возвращаемся на главную страницу перед каждым тестом,
        // чтобы гарантировать одинаковое начальное состояние
        if (driver != null && baseUrl != null) {
            driver.get(baseUrl);
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDownClass() {
        if (driver != null) {
            driver.quit();
        }
    }
}


