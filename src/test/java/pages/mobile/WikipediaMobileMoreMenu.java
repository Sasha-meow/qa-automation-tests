package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Page Object меню доп разделов Wikipedia
 */
public class WikipediaMobileMoreMenu extends BaseMobilePage {

    // Основные пункты меню More
    private final By games = By.id("org.wikipedia:id/main_drawer_games_hub_container");
    private final By places = By.id("org.wikipedia:id/main_drawer_places_container");
    private final By settings = By.id("org.wikipedia:id/main_drawer_settings_container");
    private final By donate = By.id("org.wikipedia:id/main_drawer_donate_container");

    public WikipediaMobileMoreMenu(AndroidDriver driver) {
        super(driver);

        // Ожидание появления первого пункта меню
        wait.until(ExpectedConditions.visibilityOfElementLocated(games));
    }

    /**
     * Проверяет отображение основных пунктов меню
     */
    public boolean isDisplayed() {
        return !driver.findElements(games).isEmpty() && !driver.findElements(places).isEmpty()
            && !driver.findElements(settings).isEmpty() && !driver.findElements(donate).isEmpty();
    }
}
