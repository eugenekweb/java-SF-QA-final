package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.FormsPage;
import pages.web.HomePage;
import pages.web.PracticeFormPage;

public class PracticeFormNegativeTest extends BaseWebTest {

    @Test
    public void invalidEmailShouldPreventFormSubmission() {
        String firstName = "Ivan";
        String lastName = "Ivanov";
        String invalidEmail = "not-an-email";
        String mobile = "1234567890";

        HomePage homePage = new HomePage(driver);
        FormsPage formsPage = homePage.openFormsSection();
        PracticeFormPage practiceFormPage = formsPage.openPracticeFormPage();

        practiceFormPage.fillRequiredFields(firstName, lastName, invalidEmail, mobile);
        practiceFormPage.submitForm();

        boolean modalShown = practiceFormPage.isModalDisplayedWithinShortTimeout();
        Assert.assertFalse(modalShown, "Модальное окно не должно появляться при некорректном email");
    }

    @Test
    public void emptyFirstNameShouldPreventFormSubmission() {
        String lastName = "Ivanov";
        String email = "ivan.ivanov@example.com";
        String mobile = "1234567890";

        HomePage homePage = new HomePage(driver);
        FormsPage formsPage = homePage.openFormsSection();
        PracticeFormPage practiceFormPage = formsPage.openPracticeFormPage();

        practiceFormPage.fillRequiredFields("TEMP", lastName, email, mobile);
        // очищаем имя, чтобы смоделировать отсутствие обязательного поля
        practiceFormPage.clearFirstName();
        practiceFormPage.submitForm();

        boolean modalShown = practiceFormPage.isModalDisplayedWithinShortTimeout();
        Assert.assertFalse(modalShown, "Модальное окно не должно появляться при пустом обязательном поле First Name");
    }
}


