package tests.chrome;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.WebDriver;
import pageobjects.MainPage;
import pageobjects.OrderPage;
import tests.config.WebDriverFactory;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertTrue;
import data.TestData;

public class ChromeOrderTest {


    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.createChromeDriver();
        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        driver.get("https://qa-scooter.praktikum-services.ru/");

        // Даем странице время загрузиться
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Принимаем cookie при загрузке страницы
        orderPage.acceptCookies();
    }

    private static Stream<Object[]> provideOrderData() {
        return Stream.of(
                new Object[]{
                        TestData.FirstOrder.NAME,
                        TestData.FirstOrder.SURNAME,
                        TestData.FirstOrder.ADDRESS,
                        TestData.FirstOrder.METRO_STATION,
                        TestData.FirstOrder.PHONE,
                        TestData.FirstOrder.DELIVERY_DATE,
                        TestData.FirstOrder.RENTAL_PERIOD,
                        TestData.FirstOrder.COLOR,
                        TestData.FirstOrder.COMMENT,
                        TestData.FirstOrder.USE_TOP_BUTTON
                },
                new Object[]{
                        TestData.SecondOrder.NAME,
                        TestData.SecondOrder.SURNAME,
                        TestData.SecondOrder.ADDRESS,
                        TestData.SecondOrder.METRO_STATION,
                        TestData.SecondOrder.PHONE,
                        TestData.SecondOrder.DELIVERY_DATE,
                        TestData.SecondOrder.RENTAL_PERIOD,
                        TestData.SecondOrder.COLOR,
                        TestData.SecondOrder.COMMENT,
                        TestData.SecondOrder.USE_TOP_BUTTON
                }
        );
    }

    //Параметризованный тест заказа в Chrome
    @ParameterizedTest(name = "Заказ самоката через {9} кнопку в Chrome")
    @MethodSource("provideOrderData")
    public void testOrderScooter(String name, String surname, String address, String metro,
                                 String phone, String date, String period, String color,
                                 String comment, boolean useTopButton) {

            // Выбор точки входа
            if (useTopButton) {
                orderPage.clickTopOrderButton();
            } else {
                orderPage.clickBottomOrderButton();
            }

            // Заполнение формы заказа
            orderPage.fillFirstPage(name, surname, address, metro, phone);
            orderPage.fillSecondPage(date, period, color, comment);
            orderPage.confirmOrder();

            // Проверка успешного оформления
            assertTrue(orderPage.isOrderSuccess(), "Заказ должен быть успешно оформлен в Chrome");
        }

    //Заказ через верхнюю кнопку в Chrome
    @Test
    public void testOrderWithTopButton() {
        orderPage.clickTopOrderButton();

        orderPage.fillFirstPage(
                TestData.FirstOrder.NAME,
                TestData.FirstOrder.SURNAME,
                TestData.FirstOrder.ADDRESS,
                TestData.FirstOrder.METRO_STATION,
                TestData.FirstOrder.PHONE
        );
        orderPage.fillSecondPage(
                TestData.FirstOrder.DELIVERY_DATE,
                TestData.FirstOrder.RENTAL_PERIOD,
                TestData.FirstOrder.COLOR,
                TestData.FirstOrder.COMMENT
        );
        orderPage.confirmOrder();

        assertTrue(orderPage.isOrderSuccess(),
                "Заказ через верхнюю кнопку должен быть успешным в Chrome");
    }

    //Заказ через нижнюю кнопку в Chrome
    @Test
    public void testOrderWithBottomButton() {
        orderPage.clickBottomOrderButton();

        orderPage.fillFirstPage(
                TestData.SecondOrder.NAME,
                TestData.SecondOrder.SURNAME,
                TestData.SecondOrder.ADDRESS,
                TestData.SecondOrder.METRO_STATION,
                TestData.SecondOrder.PHONE
        );
        orderPage.fillSecondPage(
                TestData.SecondOrder.DELIVERY_DATE,
                TestData.SecondOrder.RENTAL_PERIOD,
                TestData.SecondOrder.COLOR,
                TestData.SecondOrder.COMMENT
        );
        orderPage.confirmOrder();

        assertTrue(orderPage.isOrderSuccess(),
                "Заказ через нижнюю кнопку должен быть успешным в Chrome");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
