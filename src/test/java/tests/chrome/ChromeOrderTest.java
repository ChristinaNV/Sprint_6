package tests.chrome;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertTrue;
import data.TestData;

public class ChromeOrderTest extends ChromeBaseTest {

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

        String successMessage = orderPage.getSuccessMessageText();
        assertTrue(successMessage.toLowerCase().contains("заказ"),
                "Сообщение должно содержать слово 'заказ'. Фактический текст: " + successMessage);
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

        // Проверка текста сообщения
        String successMessage = orderPage.getSuccessMessageText();
        assertTrue(successMessage.toLowerCase().contains("заказ") ||
                        successMessage.toLowerCase().contains("оформлен"),
                "Сообщение должно содержать ключевые слова о заказе. Текст: " + successMessage);

        System.out.println("Текст сообщения об успешном заказе: " + successMessage);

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

        // Проверка текста сообщения
        String successMessage = orderPage.getSuccessMessageText();
        assertTrue(successMessage.toLowerCase().contains("заказ"),
                "Сообщение должно содержать слово 'заказ'. Текст: " + successMessage);

    }
}
