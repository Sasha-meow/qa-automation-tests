package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object главной страницы Home мобильного приложения Wikipedia
 */
public class WikipediaMobileHomePage extends BaseMobilePage {

    // Featured article - подзаголовок на странице Home
    private final By featuredArticle = By.xpath("//*[@text='Featured article']");

    // Названия табов внизу экрана
    private final By homeTab = By.xpath("//android.widget.TextView[@text='Home']");
    private final By searchTab = By.xpath("//android.widget.TextView[@text='Search']");
    private final By moreTab = By.xpath("//android.widget.TextView[@text='More']"
        + "/ancestor::android.view.View[@clickable='true'][1]");

    public WikipediaMobileHomePage(AndroidDriver driver) {
        super(driver);
    }

    /**
     * Открывает главную страницу приложения
     */
    public void openHomePage() {
        // Если главная страница уже открыта, повторный переход не нужен
        if (!driver.findElements(featuredArticle).isEmpty()) {
            return;
        }

        wait.until(ExpectedConditions.elementToBeClickable(homeTab)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(featuredArticle));
    }

    /**
     * Проверяет, отображается ли главная страница
     */
    public boolean isDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(featuredArticle))
            .isDisplayed();
    }

    /**
     * Открывает страницу поиска
     */
    public WikipediaMobileSearchPage openSearchPage() {
        wait.until(ExpectedConditions.elementToBeClickable(searchTab)).click();
        
        return new WikipediaMobileSearchPage(driver);
    }

    /**
     * Открывает меню доп разделов
     */
    public WikipediaMobileMoreMenu openMoreMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(moreTab)).click();

        return new WikipediaMobileMoreMenu(driver);
    }
}
