package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class OrderPage {

    private final WebDriverWait wait;
    private WebDriver driver;

    // Cookie баннер
    private final By cookieBanner = By.className("App_CookieConsent__1yUIN");
    private final By cookieAcceptButton = By.xpath("//button[text()='да все привыкли']");
    private final By pageHeader = By.className("Home_Header__iJKdX");

    // Первая страница заказа
    // Поле "Имя"
    private final By nameField = By.xpath("//input[@placeholder='* Имя']");
    // Поле "Фамилия"
    private final By surnameField = By.xpath("//input[@placeholder='* Фамилия']");
    // Поле "Адрес"
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    // Поле "Станция метро"
    private By metroField = By.xpath("//input[@placeholder='* Станция метро']");
    // Выпадающий список станции метро
    private By metroDropdownOption = By.xpath("//div[@class='select-search__select']//button");
    // Поле "Телефон"
    private By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    // Кнопка "Далее"
    private By nextButton = By.xpath("//button[text()='Далее']");

    // Вторая страница заказа
    // Поле "Когда привезти самокат"
    private By deliveryDateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    // Поле "Срок аренды"
    private By rentalPeriodField = By.className("Dropdown-arrow");
    // Опции срока аренды
    private By rentalPeriodOption = By.xpath("//div[@class='Dropdown-option']");
    // Чекбокс "Черный жемчуг"
    private By blackColorCheckbox = By.id("black");
    // Чекбокс "Серая безысходность"
    private By greyColorCheckbox = By.id("grey");
    // Поле "Комментарий"
    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    // Кнопка "Заказать"
    private  By orderButton = By.xpath("//button[text()='Заказать' and contains(@class, 'Button_Middle__1CSJM')]");

    // Модальное окно подтверждения
    // Кнопка "Да"
    private By confirmButton = By.xpath("//button[text()='Да']");
    // Сообщение об успешном заказе
    private By successMessage = By.xpath("//div[contains(@class, 'Order_ModalHeader__3FDaJ')]");

    // Кнопка «Заказать» вверху страницы
    private final By orderButtonTop = By.xpath("//button[text()='Заказать' and contains(@class, 'Button_Button__ra12g')]");

    // Кнопка «Заказать» внизу страницы
    private final By orderButtonBottom = By.xpath("(//button[text()='Заказать' and contains(@class, 'Button_Button__ra12g')])[last()]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Принятие cookie
    public void acceptCookies() {
        try {
            // Ждем появления страницы
            wait.until(ExpectedConditions.visibilityOfElementLocated(pageHeader));

            // Пробуем найти и закрыть cookie баннер если он есть
            List<WebElement> cookieBanners = driver.findElements(cookieBanner);
            if (!cookieBanners.isEmpty()) {
                WebElement acceptButton = cookieBanners.get(0).findElement(cookieAcceptButton);
                acceptButton.click();

                // Ждем скрытия баннера
                wait.until(ExpectedConditions.invisibilityOf(cookieBanners.get(0)));
            }
        } catch (Exception e) {
            System.out.println("Cookie баннер не найден или уже закрыт: " + e.getMessage());
            // Продолжаем выполнение, даже если баннер не найден
        }
    }

    // Нажатие верхней кнопки заказа
    public void clickTopOrderButton() {
        acceptCookies(); // Принимаем cookie перед кликом
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(orderButtonTop));
        scrollToElement(button);
        button.click();
    }

    // Нажатие нижней кнопки заказа
    public void clickBottomOrderButton() {
        acceptCookies(); // Принимаем cookie перед кликом
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(orderButtonBottom));
        scrollToElement(button);
        button.click();
    }

    // Заполнение первой страницы заказа
    public void fillFirstPage(String name, String surname, String address, String metro, String phone) {

        // Ждем загрузки формы
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField));

        // Заполняем основные поля
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(surnameField).sendKeys(surname);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(phoneField).sendKeys(phone);

        // Выбор станции метро с обработкой баннера
        selectMetroStation(metro);

        // Нажимаем Далее
        driver.findElement(nextButton).click();
    }

    // Выбор станции метро - простой и надежный вариант
    private void selectMetroStation(String metroStation) {
        try {
            WebElement metroElement = driver.findElement(metroField);
            scrollToElement(metroElement);

            // Кликаем на поле метро
            metroElement.click();

            // Вводим текст станции для поиска
            metroElement.sendKeys(metroStation);

            // Ждем появления вариантов и выбираем нужный
            WebElement metroOption = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='select-search__select']//button/div[text()='" + metroStation + "']")));

            scrollToElement(metroOption);
            metroOption.click();

            // Ждем, пока поле заполнится
            wait.until(ExpectedConditions.attributeContains(metroField, "value", metroStation));

        } catch (Exception e) {
            System.out.println("Ошибка при выборе станции метро '" + metroStation + "': " + e.getMessage());
        }
    }

            // Заполнение второй страницы заказа
            public void fillSecondPage (String date, String period, String color, String comment){
                // Ждем загрузки второй страницы
                wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryDateField));

                // Установка даты
                driver.findElement(deliveryDateField).sendKeys(date);

                // Выбор срока аренды
                selectRentalPeriod(period);

                // Выбор цвета
                selectColor(color);

                // Комментарий
                driver.findElement(commentField).sendKeys(comment);

                // Нажатие кнопки заказа
                WebElement orderBtn = driver.findElement(orderButton);
                scrollToElement(orderBtn);
                orderBtn.click();
            }

            // Выбор срока аренды
            private void selectRentalPeriod (String period){
                WebElement periodField = driver.findElement(rentalPeriodField);
                scrollToElement(periodField);
                periodField.click();

                WebElement periodOption = wait.until(ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@class='Dropdown-option' and text()='" + period + "']")));
                periodOption.click();
            }

            // Выбор цвета
            private void selectColor (String color){
                By colorCheckbox = "black".equals(color) ? By.id("black") : By.id("grey");
                WebElement colorElement = driver.findElement(colorCheckbox);
                scrollToElement(colorElement);
                colorElement.click();

            }

            // Подтверждение заказа
            public void confirmOrder () {
                WebElement confirmBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmButton));
                confirmBtn.click();
            }

            // Проверка успешного оформления заказа
            public boolean isOrderSuccess () {
                try {
                    WebElement successElement = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
                    return successElement.isDisplayed();
                } catch (Exception e) {
                    System.out.println("Сообщение об успехе не найдено: " + e.getMessage());
                    return false;
                }
            }

            //Получение текста сообщения об успехе
            public String getSuccessMessageText() {
                try {
                    WebElement successElement = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
                    return successElement.getText().trim();
                } catch (Exception e) {
                    System.out.println("Не удалось получить текст сообщения: " + e.getMessage());
                    return "";
                }
            }

            // Дополнительный метод для проверки конкретного текста
            public boolean isSuccessMessageContains(String expectedText) {
                  try {
                     String actualText = getSuccessMessageText();
                     return actualText.contains(expectedText);
                  } catch (Exception e) {
                      return false;
                  }
            }

    // Прокрутка к элементу с явными ожиданиями
    private void scrollToElement(WebElement element) {
        // Прокручиваем к элементу
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block: 'center', behavior: 'smooth'});", element);

        // Ждем, пока элемент станет кликабельным или видимым
        try {
            wait.until(ExpectedConditions.and(
                    ExpectedConditions.visibilityOf(element),
                    ExpectedConditions.elementToBeClickable(element)
            ));
        } catch (Exception e) {
            // Если не удалось дождаться, просто продолжаем
            System.out.println("Элемент не стал кликабельным после прокрутки: " + e.getMessage());
        }
    }
        }