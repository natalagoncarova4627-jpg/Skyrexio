package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;



public abstract class BasePage {
    public static final String DATA_TEST_PATTERN = "[data-test='%s']";
    public static final String BASE_URL = "https://www.saucedemo.com/";
    WebDriver driver;
    WebDriverWait wait;

    private final By title = By.cssSelector("[data-test='title']");

    public BasePage(WebDriver browser) {
        this.driver = browser;
        this.wait = new WebDriverWait(browser, Duration.ofSeconds(6));

    }
    public String checkTitleName() {
        return driver.findElement(title).getText();
    }
}

