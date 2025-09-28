package data;

public class TestData {

    // Данные для первого заказа
    public static class FirstOrder {
        public static final String NAME = "Иван";
        public static final String SURNAME = "Петров";
        public static final String ADDRESS = "ул. Ленина, д.1";
        public static final String METRO_STATION = "Сокольники";
        public static final String PHONE = "+79123456789";
        public static final String DELIVERY_DATE = "25.07.2025";
        public static final String RENTAL_PERIOD = "сутки";
        public static final String COLOR = "black";
        public static final String COMMENT = "Позвонить за час";
        public static final boolean USE_TOP_BUTTON = true;
    }

    // Данные для второго заказа
    public static class SecondOrder {
        public static final String NAME = "Мария";
        public static final String SURNAME = "Сидорова";
        public static final String ADDRESS = "ул. Бутырская, д.15";
        public static final String METRO_STATION = "Савёловская";
        public static final String PHONE = "+79098765432";
        public static final String DELIVERY_DATE = "26.06.2025";
        public static final String RENTAL_PERIOD = "двое суток";
        public static final String COLOR = "grey";
        public static final String COMMENT = "Не звонить";
        public static final boolean USE_TOP_BUTTON = false;
    }

    // Тексты вопросов
    public static final String[] ACCORDION_QUESTIONS = {
            "Сколько это стоит? И как оплатить?",
            "Хочу сразу несколько самокатов! Так можно?",
            "Как рассчитывается время аренды?",
            "Можно ли заказать самокат прямо на сегодня?",
            "Можно ли продлить заказ или вернуть самокат раньше?",
            "Вы привозите зарядку вместе с самокатом?",
            "Можно ли отменить заказ?",
            "Я жизу за МКАДом, привезёте?"
    };

    // Тексты ответов для проверки
    public static final String[] ACCORDION_ANSWERS = {
            "Сутки — 400 рублей. Оплата курьеру — наличными или картой.",
            "Пока что у нас так: один заказ — один самокат. Если хотите покататься с друзьями, можете просто сделать несколько заказов — один за другим.",
            "Допустим, вы оформляете заказ на 8 мая. Мы привозим самокат 8 мая в течение дня. Отсчёт времени аренды начинается с момента, когда вы оплатите заказ курьеру. Если мы привезли самокат 8 мая в 20:30, суточная аренда закончится 9 мая в 20:30.",
            "Только начиная с завтрашнего дня. Но скоро станем расторопнее.",
            "Пока что нет! Но если что-то срочное — всегда можно позвонить в поддержку по красивому номеру 1010.",
            "Самокат приезжает к вам с полной зарядкой. Этого хватает на восемь суток — даже если будете кататься без ног и рук.",
            "Да, пока самокат не привезли. Штрафа не будет, объяснительной записки тоже не попросим. Все же свои.",
            "Да, обязательно. Всем самокатов! И Москве, и Московской области."
    };

}
