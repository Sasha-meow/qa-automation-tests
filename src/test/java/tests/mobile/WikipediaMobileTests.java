package tests.mobile;

import org.testng.annotations.Test;
import pages.mobile.WikipediaMobileHomePage;
import pages.mobile.WikipediaMobileSearchPage;
import pages.mobile.WikipediaMobileArticlePage;
import pages.mobile.WikipediaMobileMoreMenu;

import static org.testng.Assert.assertTrue;

/**
 * Набор тестов мобильного приложения Wikipedia
 */
public class WikipediaMobileTests extends BaseMobileTest {

    /**
     * Проверяет отображение главной страницы приложения
     */
    @Test
    public void homePageShouldBeDisplayed() {
        WikipediaMobileHomePage homePage = new WikipediaMobileHomePage(driver);
        homePage.openHomePage();

        assertTrue(homePage.isDisplayed(), "Home page should display the Featured article section");
    }

    /**
     * Проверяет наличие основных пунктов меню More
     */
    @Test
    public void moreMenuShouldDisplayAllOptions() {
        WikipediaMobileHomePage homePage = new WikipediaMobileHomePage(driver);

        WikipediaMobileMoreMenu moreMenu = homePage.openMoreMenu();

        assertTrue(moreMenu.isDisplayed(),
            "More menu should contain Games, Places, Settings and Donate");
    }

    /**
     * Проверяет выполнение поиска статьи по заданному запросу
     */
    @Test
    public void searchForArticle() {
        WikipediaMobileHomePage homePage = new WikipediaMobileHomePage(driver);
        WikipediaMobileSearchPage searchPage = homePage.openSearchPage();

        searchPage.searchFor("Java");

        assertTrue(searchPage.areSearchResultsDisplayed(), "Search results should be displayed");
    }

    /**
     * Проверяет открытие первой статьи из результатов поиска
     */
    @Test
    public void openFirstSearchResult() {
        WikipediaMobileHomePage homePage = new WikipediaMobileHomePage(driver);
        WikipediaMobileSearchPage searchPage = homePage.openSearchPage();

        searchPage.searchFor("Selenium");

        WikipediaMobileArticlePage articlePage = searchPage.openFirstSearchResult();

        assertTrue(articlePage.isDisplayed(), "The first search result should be opened");
    }
}
