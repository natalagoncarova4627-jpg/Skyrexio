package tests;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class ProductTest extends BaseTest {

    List<String> goodsList = List.of(
            "Test.allTheThings() T-Shirt (Red)",
            "Sauce Labs Onesie",
            "Sauce Labs Fleece Jacket"
    );

    @Test
    public void checkGoodsAdded() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        assertTrue(productPage.isTitleIsDisplayed(), "Заголовок Products не отображается");
        assertEquals("Products", productPage.checkTitleName());

        for (String goods : goodsList) {
            productPage.addGoodsToCart(goods);
        }
        assertEquals("3", productPage.checkCounterValue(), "Неверное количество товаров в корзине");
        assertEquals("rgb(226, 35, 26)", productPage.getCounterColor(), "Цвет счетчика не красный");



        productPage.switchToCart();

        assertEquals("Your Cart", cartPage.checkTitleName());
        assertEquals(3, cartPage.getProductsNames().size());
        assertFalse(cartPage.getProductsNames().isEmpty(), "Список товаров пуст");
        assertTrue(cartPage.getProductsNames().contains("Sauce Labs Onesie"));
    }
}




