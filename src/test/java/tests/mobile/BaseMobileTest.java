package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import utils.ConfigReader;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

/**
 * Базовый класс для мобильных тестов Wikipedia
 */
public class BaseMobileTest {

    protected AndroidDriver driver;

    /**
     * Настраивает параметры Android-устройства и запускает сессию Appium
     */
    @BeforeClass
    public void setUp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();

        options.setPlatformName("Android");
        options.setDeviceName(ConfigReader.get("android.device.name"));
        options.setPlatformVersion(ConfigReader.get("android.platform.version"));
        options.setAppPackage(ConfigReader.get("android.app.package"));
        options.setAppActivity(ConfigReader.get("android.app.activity"));
        options.setAutomationName("UiAutomator2");

        // Сохраняет данные приложения между перезапусками
        options.setNoReset(true);

        driver = new AndroidDriver(new URL(ConfigReader.get("appium.server.url")), options);

        // Отключает неявные ожидания
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    }

    /**
     * Перезапускает приложение перед каждым тестом
     */
    @BeforeMethod
    public void restartApplication() {
        String appPackage = ConfigReader.get("android.app.package");

        driver.terminateApp(appPackage);
        driver.activateApp(appPackage);
    }

    /**
     * Завершает сессию Appium после выполнения тестов
     */
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
