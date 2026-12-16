package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object страницы открытой статьи Wikipedia
 */
public class WikipediaArticlePage extends BaseWebPage {

    // Заголовок статьи
    private final By articleHeading = By.id("firstHeading");

    public WikipediaArticlePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Ожидает загрузки и отображения страницы статьи
     */
    public void waitUntilDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(articleHeading));

        // Проверяет, что браузер перешёл на страницу статьи
        wait.until(ExpectedConditions.urlContains("/wiki/"));
    }

    /**
     * Проверяет отображение заголовка и наличие заголовка вкладки браузера
     */
    public boolean isDisplayed() {
        return !driver.findElements(articleHeading).isEmpty() && driver.findElement(articleHeading)
            .isDisplayed() && !driver.getTitle().isEmpty();
    }

    /**
     * Возвращает заголовок открытой статьи
     */
    public String getTitle() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(articleHeading)).getText();
    }

    /**
     * Возвращает URL текущей страницы
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
