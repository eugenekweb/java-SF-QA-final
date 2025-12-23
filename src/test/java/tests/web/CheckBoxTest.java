package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.CheckBoxPage;
import pages.web.ElementsPage;
import pages.web.HomePage;

public class CheckBoxTest extends BaseWebTest {

    @Test
    public void selectingDesktopCheckboxShouldAppearInResult() {
        HomePage homePage = new HomePage(driver);
        ElementsPage elementsPage = homePage.openElementsSection();
        CheckBoxPage checkBoxPage = elementsPage.openCheckBoxPage();

        checkBoxPage.expandAll();
        checkBoxPage.selectDesktop();

        String resultText = checkBoxPage.getResultText().toLowerCase();
        Assert.assertTrue(resultText.contains("desktop"), "Результат не содержит выбранный элемент 'desktop'");
    }
}


