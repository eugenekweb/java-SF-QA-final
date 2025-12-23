package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.ElementsPage;
import pages.web.HomePage;
import pages.web.TextBoxPage;

public class TextBoxTest extends BaseWebTest {

    @Test
    public void textBoxFormShouldDisplayEnteredData() {
        String fullName = "Test User";
        String email = "test.user@example.com";
        String currentAddress = "Current address";
        String permanentAddress = "Permanent address";

        HomePage homePage = new HomePage(driver);
        ElementsPage elementsPage = homePage.openElementsSection();
        TextBoxPage textBoxPage = elementsPage.openTextBoxPage();

        textBoxPage.fillForm(fullName, email, currentAddress, permanentAddress);
        textBoxPage.submit();

        String outputName = textBoxPage.getOutputName();
        String outputEmail = textBoxPage.getOutputEmail();
        String outputBlock = textBoxPage.getOutputBlockText();

        Assert.assertTrue(outputName.contains(fullName), "Имя в блоке результата не соответствует ожидаемому");
        Assert.assertTrue(outputEmail.contains(email), "Email в блоке результата не соответствует ожидаемому");
        Assert.assertTrue(outputBlock.contains(currentAddress), "Текущий адрес не найден в блоке результата");
        Assert.assertTrue(outputBlock.contains(permanentAddress), "Постоянный адрес не найден в блоке результата");
    }
}


