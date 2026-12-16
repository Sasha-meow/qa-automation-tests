package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object главной страницы веб-версии Wikipedia
 */
public class WikipediaMainPage extends BaseWebPage {

    private static final String MAIN_URL = "https://ru.wikipedia.org/";

    private final By logo = By.cssSelector(".mw-logo");
    private final By searchInput = By.cssSelector("input[name='search']");

    // Ссылки основной навигации и меню боковой панели
    private final By navigationLinks = By.cssSelector(
        "#p-navigation a, .vector-menu-content-list a");

    // Checkbox раскрытия главного меню Wikipedia
    private final By mainMenuCheckbox = By.id("vector-main-menu-dropdown-checkbox");

    private final By englishLink = By.linkText("English");

    private final By randomArticleLink = By.linkText("Случайная статья");

    public WikipediaMainPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Открывает главную страницу Wikipedia
     */
    public void open() {
        driver.get(MAIN_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(logo));
    }

    /**
     * Проверяет отображение логотипа Wikipedia
     */
    public boolean isLogoDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(logo)).isDisplayed();
    }

    /**
     * Возвращает количество ссылок в навигации
     */
    public int getNavigationLinksCount() {
        return driver.findElements(navigationLinks).size();
    }

    /**
     * Выполняет поиск по заданному запросу
     */
    public WikipediaSearchResultsPage searchFor(String query) {

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.clear();

        // Тильда для отображения результатов поиска списком
        input.sendKeys("~" + query);
        input.sendKeys(Keys.ENTER);

        return new WikipediaSearchResultsPage(driver);
    }

    /**
     * Открывает случайную статью Wikipedia
     */
    public WikipediaArticlePage openRandomArticle() {
        openMainMenu();

        WebElement randomLink = wait.until(
            ExpectedConditions.presenceOfElementLocated(randomArticleLink));
        clickWithJavaScript(randomLink);

        WikipediaArticlePage articlePage = new WikipediaArticlePage(driver);
        articlePage.waitUntilDisplayed();

        return articlePage;
    }

    /**
     * Переключает язык Wikipedia на английский
     */
    public void switchToEnglish() {
        openMainMenu();

        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(englishLink));
        clickWithJavaScript(link);

        wait.until(ExpectedConditions.urlContains("en.wikipedia.org"));
    }

    /**
     * Открывает главное меню навигации
     */
    private void openMainMenu() {
        WebElement checkbox = wait.until(
            ExpectedConditions.presenceOfElementLocated(mainMenuCheckbox));
        clickWithJavaScript(checkbox);
    }
}
