package tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.mobile.ArticlePage;
import pages.mobile.HomePage;
import pages.mobile.SearchPage;

public class WikipediaArticleTitleTest extends BaseMobileTest {

    @Test
    public void openSpecificArticleAndCheckTitle() {
        String query = "Spring Boot";
        String expectedTitle = "Spring Boot";

        HomePage homePage = new HomePage(driver);
        SearchPage searchPage = homePage.openSearch();
        searchPage.typeSearchQuery(query);

        ArticlePage articlePage = searchPage.openResultWithTitle(expectedTitle);
        String actualTitle = articlePage.getTitleText();

        Assert.assertEquals(actualTitle, expectedTitle,
                "Заголовок открытой статьи не совпадает с ожидаемым");
    }
}


