package tests.web;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.web.FormsPage;
import pages.web.HomePage;
import pages.web.PracticeFormPage;

public class PracticeFormTest extends BaseWebTest {

    @Test
    public void practiceFormShouldShowSubmittedDataInModal() {
        String firstName = "Ivan";
        String lastName = "Ivanov";
        String email = "ivan.ivanov@example.com";
        String mobile = "1234567890";

        HomePage homePage = new HomePage(driver);
        FormsPage formsPage = homePage.openFormsSection();
        PracticeFormPage practiceFormPage = formsPage.openPracticeFormPage();

        practiceFormPage.fillRequiredFields(firstName, lastName, email, mobile);
        practiceFormPage.submitForm();

        String modalTitle = practiceFormPage.getModalTitle();
        String studentName = practiceFormPage.getSubmittedStudentName();

        Assert.assertEquals(modalTitle, "Thanks for submitting the form",
                "Заголовок модального окна не соответствует ожидаемому");
        Assert.assertEquals(studentName, firstName + " " + lastName,
                "Имя студента в таблице результатов не соответствует отправленным данным");
    }
}


