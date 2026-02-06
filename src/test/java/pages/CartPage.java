package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.ArrayList;
import java.util.List;

public class CartPage extends BasePage {


    private final By allProductsLocator = By.cssSelector(".inventory_item_name");
    private final By title = By.cssSelector(String.format(DATA_TEST_PATTERN, "title"));

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String checkTitleName() {
        return driver.findElement(title).getText();
    }

    public boolean isTitleIsDisplayed() {
        return driver.findElement(title).isDisplayed();
    }

    public List<String> getProductsNames() {
        List<WebElement> elements = driver.findElements(allProductsLocator);
        List<String> names = new ArrayList<>();

        for (WebElement element : elements) {
            names.add(element.getText());
        }
        return names;
    }
}




