package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import pageobjects.MainPage;
import pageobjects.OrderPage;
import tests.config.TestConfig;
import tests.config.WebDriverFactory;

public class BaseTest {

    protected WebDriver driver;
    protected MainPage mainPage;
    protected OrderPage orderPage;

    @BeforeEach
    public void setUp() {
        // Создаем драйвер
        driver = createDriver();

        // Инициализируем Page Objects
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);

        // Переходим на страницу
        driver.get(TestConfig.BASE_URL);

        // Даем странице время загрузиться
        waitForPageLoad();

        // Принимаем cookie
        orderPage.acceptCookies();
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    // Метод для создания драйвера (можно переопределить в наследниках)
    protected WebDriver createDriver() {
        return WebDriverFactory.createChromeDriver(); // по умолчанию Chrome
    }

    // Метод для ожидания загрузки страницы
    protected void waitForPageLoad() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}
