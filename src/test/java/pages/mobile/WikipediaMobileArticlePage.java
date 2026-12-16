package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object страницы открытой статьи Wikipedia
 */
public class WikipediaMobileArticlePage extends BaseMobilePage {

    // Контейнер с заголовком статьи
    private final By articleHeader = By.id("org.wikipedia:id/page_header_view");

    public WikipediaMobileArticlePage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Ожидает отображения статьи
     */
    public void waitUntilDisplayed() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(articleHeader));
    }

    /**
     * Проверяет, отображается ли статья
     */
    public boolean isDisplayed() {
        return !driver.findElements(articleHeader).isEmpty() && driver.findElement(articleHeader)
            .isDisplayed();
    }
}
