package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;


public class ProductPage extends BasePage {
    private static final String ADD_TO_CART_PATTERN = "//*[text()='%s']/ancestor::div[@class='inventory_item']//button[text()='Add to cart']";
    private final By title = By.cssSelector("[data-test='title']");
    private final By cartCounter = By.cssSelector(".shopping_cart_badge");
    private final By cartLink = By.cssSelector(".shopping_cart_link");

    public ProductPage(WebDriver browser) {
        super(browser);
    }

    public boolean isTitleIsDisplayed() {
        return driver.findElement(title).isDisplayed();
    }

    public String getTitle() {
        return driver.findElement(title).getText();
    }
    public String checkTitleName() {
        return getTitle();
    }
    public void addGoodsToCart(String goodsName) {
        By addToCart = By.xpath(String.format(ADD_TO_CART_PATTERN, goodsName));
        driver.findElement(addToCart).click();
    }

    public void addGoodsToCart(int goodsIndex) {
        List<WebElement> buttons = driver.findElements(By.xpath("//button[text()='Add to cart']"));
        if (goodsIndex < buttons.size()) {
            buttons.get(goodsIndex).click();
        }
    }

    public String checkCounterValue() {
        return driver.findElement(cartCounter).getText();
    }

    public String getCounterColor() {
        return driver.findElement(cartCounter).getCssValue("background-color");
    }

    public void switchToCart() {
        driver.findElement(cartLink).click();
    }
}



