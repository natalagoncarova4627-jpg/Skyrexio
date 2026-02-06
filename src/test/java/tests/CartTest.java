package tests;

import org.testng.annotations.Test;
import pages.ProductPage;

import static org.testng.Assert.assertEquals;
import static org.testng.AssertJUnit.assertFalse;
import static org.testng.AssertJUnit.assertTrue;

public class CartTest extends  BaseTest{
    final String goodsName = "Sauce Labs Onesie";


    @Test
    public void checkGoodsAdded() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertEquals(productPage.checkTitleName() , "Products");

        productPage.addGoodsToCart(goodsName);
        productPage.switchToCart();

        assertFalse(cartPage.getProductsNames().isEmpty());
        assertEquals(cartPage.getProductsNames().size(), 1);
        assertEquals(cartPage.checkTitleName(), "Your Cart");
        assertTrue(cartPage.getProductsNames().contains(goodsName));

    }
}
