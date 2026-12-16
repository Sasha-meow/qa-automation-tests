package tests.web;

import org.testng.annotations.Test;

import pages.web.WikipediaMainPage;
import pages.web.WikipediaSearchResultsPage;
import pages.web.WikipediaArticlePage;

import static org.testng.Assert.assertTrue;
import static org.testng.Assert.assertFalse;

/**
 * Набор тестов веб-версии Wikipedia
 */
public class WikipediaWebTests extends BaseWebTest {

    /**
     * Проверяет открытие главной страницы и наличие элементов навигации
     */
    @Test
    public void mainPageIsOpened() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);
        mainPage.open();

        assertTrue(mainPage.isLogoDisplayed(), "Logo should be displayed on main page");

        assertTrue(mainPage.getNavigationLinksCount() > 0, "Navigation links should be present");
    }

    /**
     * Проверяет отображение результатов поиска и заголовка первого результата
     */
    @Test
    public void searchReturnsResults() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);
        mainPage.open();

        WikipediaSearchResultsPage resultsPage = mainPage.searchFor("Selenium");

        assertTrue(resultsPage.isResultsContainerDisplayed(),
            "Search results container should be displayed");
        assertFalse(resultsPage.getFirstResultTitle().isEmpty(),
            "First result title should not be empty");
    }

    /**
     * Проверяет открытие первой статьи из результатов поиска
     */
    @Test
    public void openFirstSearchResult() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);
        mainPage.open();

        WikipediaSearchResultsPage resultsPage = mainPage.searchFor("Java");
        String firstTitle = resultsPage.getFirstResultTitle();

        WikipediaArticlePage articlePage = resultsPage.openFirstResult();

        assertTrue(articlePage.isDisplayed(), "Article page should be displayed");
        assertTrue(driver.getTitle().contains(firstTitle),
            "Opened article title should match search result title");
    }

    /**
     * Проверяет переход к случайной статье Wikipedia
     */
    @Test
    public void navigationToRandomArticleWorks() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);
        mainPage.open();

        WikipediaArticlePage articlePage = mainPage.openRandomArticle();

        assertTrue(articlePage.getCurrentUrl().contains("/wiki/"),
            "Should navigate to an article page");
        assertFalse(articlePage.getTitle().isEmpty(), "Article heading should not be empty");
    }

    /**
     * Проверяет переключение на английскую версию Wikipedia
     */
    @Test
    public void switchToEnglishVersion() {
        WikipediaMainPage mainPage = new WikipediaMainPage(driver);
        mainPage.open();

        mainPage.switchToEnglish();

        assertTrue(driver.getCurrentUrl().contains("en.wikipedia.org"),
            "Should navigate to English Wikipedia");
        assertFalse(driver.getTitle().isEmpty(), "Page title should not be empty");
    }
}
