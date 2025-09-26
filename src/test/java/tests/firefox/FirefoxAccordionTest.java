package tests.firefox;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;
import pageobjects.MainPage;
import tests.config.WebDriverFactory;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FirefoxAccordionTest {

    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        driver = WebDriverFactory.createFirefoxDriver();
        mainPage = new MainPage(driver);
        driver.get("https://qa-scooter.praktikum-services.ru/");
    }

    //Проверка загрузки главной страницы в Firefox
    @Test
    public void testMainPageLoads() {
        assertTrue(mainPage.isPageLoaded(), "Главная страница должна загружаться в Firefox");
    }

    //Параметризованный тест "Вопросов о важном" в Firefox
    @ParameterizedTest(name = "Проверка аккордеона: вопрос #{0} в Firefox")
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7})
    public void testAccordionItems(int questionIndex) {
        // Нажимаем на вопрос
        mainPage.clickAccordionQuestion(questionIndex);

        // Проверяем, что ответ отображается
        assertTrue(mainPage.isAccordionAnswerDisplayed(questionIndex),
                "Ответ на вопрос " + questionIndex + " должен отображаться после клика в Firefox");

        // Проверяем, что текст ответа не пустой
        String answerText = mainPage.getAccordionAnswerText(questionIndex);
        assertFalse(answerText.isEmpty(),
                "Текст ответа на вопрос " + questionIndex + " не должен быть пустым в Firefox");
    }

    //Проверка последовательного открытия всех вопросов в Firefox
    @Test
    public void testAllAccordionItemsSequentially() {
        for (int i = 0; i < 8; i++) {
            mainPage.clickAccordionQuestion(i);
            assertTrue(mainPage.isAccordionAnswerDisplayed(i),
                    "Ответ на вопрос " + i + " должен отображаться в Firefox");
        }
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

}
