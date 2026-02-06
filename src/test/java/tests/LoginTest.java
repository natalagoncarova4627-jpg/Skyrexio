package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;
import static user.UserFactory.withAdminPermission;

public class LoginTest extends BaseTest {

    @Test
    public void correctLogin() {
        loginPage.open();
        loginPage.login(withAdminPermission());

        assertTrue(productPage.isTitleIsDisplayed(), "Заголовок не виден");
        assertEquals("Products", productPage.getTitle(), "Неверный заголовок");
    }

    static Stream<Arguments> incorrectLoginData() {
        return Stream.of(
                arguments("locked_out_user", "secret_sauce", "Epic sadface: Sorry, this user has been locked out."),
                arguments("", "secret_sauce", "Epic sadface: Username is required"),
                arguments("locked_out_user", "", "Epic sadface: Password is required"),
                arguments("Locked_out_user", "secret_sauce", "Epic sadface: Username and password do not match any user in this service")
        );
    }

    @ParameterizedTest(name = "Тест {index}: {2}")
    @MethodSource("incorrectLoginData")
    public void incorrectLogin(String user, String password, String errorMsg) {
        loginPage.open();
        loginPage.login(user, password);

        assertTrue(loginPage.isErrorDisplayed(), "Нет сообщения об ошибке");
        assertEquals(errorMsg, loginPage.getErrorText(), "Неверный текст сообщения");
    }

    @AfterEach
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}









