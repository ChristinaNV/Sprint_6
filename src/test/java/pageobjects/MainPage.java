package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MainPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Раздел "Вопросы о важном"
    private By importantQuestionsSection = By.className("Home_FourPart__1uthg");

    // Кнопки вопросов
    private By accordionButtons = By.className("accordion__button");

    // Панели ответов на вопросы
    private By accordionPanels = By.className("accordion__panel");

    // Заголовок страницы
    private By pageHeader = By.className("Home_Header__iJKdX");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Нажатие на Вопрос по индексу
    public void clickAccordionQuestion(int index) {
        List<WebElement> questions = driver.findElements(accordionButtons);
        if (index < questions.size()) {
            WebElement question = questions.get(index);
            scrollToElement(question);
            question.click();
        }
    }

    // Проверка, что ответ отображается
    public boolean isAccordionAnswerDisplayed(int index) {
        List<WebElement> answers = driver.findElements(accordionPanels);
        if (index < answers.size()) {
            return wait.until(ExpectedConditions.visibilityOf(answers.get(index))).isDisplayed();
        }
        return false;
    }

    // Получение текста ответа
    public String getAccordionAnswerText(int index) {
        List<WebElement> answers = driver.findElements(accordionPanels);
        if (index < answers.size()) {
            WebElement answer = answers.get(index);
            // Ждем пока ответ станет видимым
            wait.until(ExpectedConditions.visibilityOf(answer));
            return answer.getText();
        }
        return "";
    }

    // Прокрутка к элементу
    private void scrollToElement(WebElement element) {
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        try {
            Thread.sleep(500); // Небольшая пауза после прокрутки
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Проверка загрузки страницы
    public boolean isPageLoaded() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
