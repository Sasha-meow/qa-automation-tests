package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WikipediaSearchResultsPage extends BaseWebPage {

    // Ссылка на заголовок первой найденной статьи из списка
    private final By firstResultLink = By.cssSelector(".mw-search-result-heading a");
    // Заголовок, если вместо списка результатов сразу открылась страница статьи
    private final By firstHeading = By.id("firstHeading");

    public WikipediaSearchResultsPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Проверяет отображение результатов поиска или открытой статьи
     */
    public boolean isResultsContainerDisplayed() {
        return wait.until(
            ExpectedConditions.or(ExpectedConditions.visibilityOfElementLocated(firstResultLink),
                ExpectedConditions.visibilityOfElementLocated(firstHeading))) != null;
    }

    /**
     * Возвращает заголовок первого результата поиска
     */
    public String getFirstResultTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(firstResultLink)).getText();
    }

    /**
     * Открывает первую статью из результатов поиска
     */
    public WikipediaArticlePage openFirstResult() {
        wait.until(ExpectedConditions.elementToBeClickable(firstResultLink)).click();

        WikipediaArticlePage articlePage = new WikipediaArticlePage(driver);
        articlePage.waitUntilDisplayed();

        return articlePage;
    }
}
