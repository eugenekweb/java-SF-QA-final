package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.ElementsPage;
import pages.web.HomePage;
import pages.web.WebTablesPage;

public class WebTablesTest extends BaseWebTest {

    @Test
    public void newRecordShouldAppearInWebTable() {
        String email = "new.user@example.com";

        HomePage homePage = new HomePage(driver);
        ElementsPage elementsPage = homePage.openElementsSection();
        WebTablesPage webTablesPage = elementsPage.openWebTablesPage();

        webTablesPage.openAddRecordForm();
        webTablesPage.fillNewRecord("New", "User", email, "30", "50000", "QA");
        webTablesPage.submitNewRecord();

        Assert.assertTrue(
                webTablesPage.isEmailPresentInTable(email),
                "В таблице не найдена строка с email: " + email
        );
    }
}


