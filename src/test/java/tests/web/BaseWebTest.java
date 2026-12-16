package tests.web;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import utils.ConfigReader;

import java.time.Duration;

/**
 * Базовый класс для веб-тестов Wikipedia
 */
public class BaseWebTest {

    protected WebDriver driver;

    /**
     * Настраивает ChromeDriver и запускает браузер перед выполнением тестов
     */
    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        if (Boolean.parseBoolean(ConfigReader.get("headless", "false"))) {
            options.addArguments("--headless=new");
        }

        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);

        // Отключает неявные ожидания
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        // Ограничивает время ожидания полной загрузки страницы
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    /**
     * Закрывает браузер и завершает WebDriver-сессию после выполнения тестов
     */
    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
