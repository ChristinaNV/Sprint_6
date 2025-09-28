package tests.chrome;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ChromeAccordionTest extends ChromeBaseTest {

    @Test
    // Проверка загрузки главной страницы в Chrome

    public void testMainPageLoads() {
        assertTrue(mainPage.isPageLoaded(), "Главная страница должна загружаться");
    }

    @ParameterizedTest(name = "Проверка Важных вопросов: вопрос #{0} в Chrome")
    @ValueSource(ints = {0, 1, 2, 3, 4, 5, 6, 7})
    // "Параметризованный тест в Chrome"
    public void testAccordionItems(int questionIndex) {
        // Нажимаем на вопрос
        mainPage.clickAccordionQuestion(questionIndex);

        // Проверяем, что ответ отображается
        assertTrue(mainPage.isAccordionAnswerDisplayed(questionIndex),
                "Ответ на вопрос " + questionIndex + " должен отображаться после клика");

        // Проверяем, что текст ответа не пустой
        String answerText = mainPage.getAccordionAnswerText(questionIndex);
        assertFalse(answerText.isEmpty(),
                "Текст ответа на вопрос " + questionIndex + " не должен быть пустым");
    }
}
