package tests.mobile;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.mobile.ArticlePage;
import pages.mobile.HomePage;
import pages.mobile.SearchPage;

public class WikipediaSearchTest extends BaseMobileTest {

    @Test
    public void searchArticleByKeywordAndOpenIt() {
        String query = "Circuit breaker";

        HomePage homePage = new HomePage(driver);
        SearchPage searchPage = homePage.openSearch();
        searchPage.typeSearchQuery(query);

        ArticlePage articlePage = searchPage.openFirstResult();
        String title = articlePage.getTitleText();

        Assert.assertTrue(
                title.toLowerCase().contains(query.toLowerCase()),
                "Заголовок статьи не содержит ожидаемое ключевое слово: " + query
        );
    }
}


