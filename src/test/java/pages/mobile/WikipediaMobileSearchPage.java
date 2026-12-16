package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object страницы поиска Wikipedia
 */
public class WikipediaMobileSearchPage extends BaseMobilePage {

    private final By searchCard = By.id("org.wikipedia:id/search_card");
    private final By searchInput = By.id("org.wikipedia:id/search_src_text");

    // Первый кликабельный элемент с текстом в результатах поиска
    private final By firstSearchResult = By.xpath(
        "(//android.view.View[@clickable='true']" + "[.//android.widget.TextView])[1]");

    public WikipediaMobileSearchPage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Выполняет поиск по заданному запросу
     */
    public void searchFor(String query) {

        // Ожидает появления карточки поиска, если она ещё не отображается
        if (driver.findElements(searchCard).isEmpty()) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(searchCard));
        }

        wait.until(ExpectedConditions.elementToBeClickable(searchCard)).click();

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));

        input.clear();
        input.sendKeys(query);

        // Ожидает появления первого результата
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstSearchResult));
    }

    /**
     * Проверяет наличие результатов поиска
     */
    public boolean areSearchResultsDisplayed() {
        return !driver.findElements(firstSearchResult).isEmpty();
    }

    /**
     * Открывает первую статью из результатов поиска
     */
    public WikipediaMobileArticlePage openFirstSearchResult() {

        WebElement result = wait.until(ExpectedConditions.elementToBeClickable(firstSearchResult));
        result.click();

        // Создаёт Page Object статьи и ожидает загрузки её содержимого
        WikipediaMobileArticlePage articlePage = new WikipediaMobileArticlePage(driver);
        articlePage.waitUntilDisplayed();

        return articlePage;
    }
}
