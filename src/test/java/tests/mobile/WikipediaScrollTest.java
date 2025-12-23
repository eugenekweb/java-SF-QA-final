package tests.mobile;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.mobile.ArticlePage;
import pages.mobile.HomePage;
import pages.mobile.SearchPage;

public class WikipediaScrollTest extends BaseMobileTest {

    @Test
    public void scrollArticleToSpecificSection() {
        String query = "Software testing";
        String sectionText = "Requirements gap";

        HomePage homePage = new HomePage(driver);
        SearchPage searchPage = homePage.openSearch();
        searchPage.typeSearchQuery(query);

        ArticlePage articlePage = searchPage.openFirstResult();
        WebElement section = articlePage.scrollToText(sectionText);

        Assert.assertNotNull(section, "Элемент с текстом '" + sectionText + "' не найден при прокрутке");
        Assert.assertTrue(section.isDisplayed(), "Элемент с текстом '" + sectionText + "' не отображается на экране");
    }
}


