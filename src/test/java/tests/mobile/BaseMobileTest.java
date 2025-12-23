package tests.mobile;

import drivers.MobileDriverFactory;
import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import pages.mobile.OnboardingPage;

public abstract class BaseMobileTest {

    protected AndroidDriver driver;

    @BeforeClass
    public void setUpClass() throws InterruptedException {
        driver = MobileDriverFactory.createAndroidDriver();
        new OnboardingPage(driver).skipIfPresent();
        Thread.sleep(2000);
    }

    @AfterClass(alwaysRun = true)
    public void tearDownClass() {
        if (driver != null) {
            driver.quit();
        }
    }
}
