package tests.chrome;

import org.openqa.selenium.WebDriver;
import tests.BaseTest;
import tests.config.WebDriverFactory;

public class ChromeBaseTest extends BaseTest {

    @Override
    protected WebDriver createDriver() {
        return WebDriverFactory.createChromeDriver();
    }

}
