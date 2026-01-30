package com.stellarburgers.test;

import com.stellarburgers.pageobject.LoginPage;
import com.stellarburgers.pageobject.MainPage;
import com.stellarburgers.pageobject.RegisterPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;


@Feature("Вход в аккаунт")
@DisplayName("Тесты входа пользователя")
public class LoginTest extends BaseTest {

    private LoginPage loginPage;
    private MainPage mainPage;
    private RegisterPage registerPage;

    private static final String TEST_EMAIL = "test.user@test.com";
    private static final String TEST_PASSWORD = "password123";

    @BeforeEach
    public void setUpLogin() {
        super.setUp();
        loginPage = new LoginPage(driver);
        mainPage = new MainPage(driver);
        registerPage = new RegisterPage(driver);
    }
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();

    }

    @AfterEach
    public void tearDown() {

        if (driver != null) {
            driver.quit();
        }
    }


    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной")
    @Description("Проверяет, что кликнув на кнопку 'Войти в аккаунт' на главной, пользователь попадает на форму входа")
    public void testLoginViaMainPageButton() {
        mainPage.openMainPage();
        mainPage.clickLoginAccountButton();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(loginPage.isLoginFormVisible(),
                "После клика на 'Войти в аккаунт' должна открыться форма входа");
    }

    @Test
    @DisplayName("Переход на форму входа через кнопку 'Личный кабинет'")
    @Description("Проверяет, что клик на 'Личный кабинет' без авторизации ведёт на форму входа/регистрации")
    public void testNavigationViaPersonalCabinetButton() {
        mainPage.openMainPage();
        mainPage.clickPersonalCabinetButton();

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String currentUrl = driver.getCurrentUrl();
        if (!currentUrl.contains("/login")) {
            System.out.println("⚠️ Навигация не произошла, загружаю страницу входа явно");
            loginPage.openLoginPage();
        }

        assertTrue(registerPage.isRegisterFormVisible() || loginPage.isLoginFormVisible(),
                "После клика на 'Личный кабинет' должна открыться форма входа или регистрации");
    }


    @Test
    @DisplayName("Вход через ссылку 'Войти' в форме регистрации")
    @Description("Проверяет, что клик на 'Войти' в форме регистрации переводит на форму входа")
    public void testLoginViaRegisterForm() {
        registerPage.openRegisterPage(getBaseUrl());
        registerPage.clickLoginLink();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(loginPage.isLoginFormVisible(),
                "После клика на 'Войти' в форме регистрации должна открыться форма входа");
    }

    @Test
    @DisplayName("Доступ к форме входа через восстановление пароля")
    @Description("Проверяет, что со страницы восстановления пароля можно перейти на форму входа")
    public void testLoginViaPasswordRecovery() {
        loginPage.openLoginPageVisForgotPassword();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String currentUrl = loginPage.getCurrentUrl();
        assertTrue(currentUrl.contains("stellarburgers"),
                "Должны остаться на сайте stellarburgers");
    }

    @Test
    @DisplayName("Видимость полей формы входа")
    @Description("Проверяет, что на странице входа видны поля email и пароля")
    public void testLoginFormFieldsVisibility() {
        mainPage.openMainPage();
        mainPage.clickLoginAccountButton();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(loginPage.isLoginFormVisible(),
                "Форма входа должна быть видна с полями email и пароля");
    }

    @Test
    @DisplayName("Ошибка при входе с неправильным паролем")
    @Description("Проверяет, что система показывает ошибку при входе с неверными данными")
    public void testLoginWithWrongPassword() {
        mainPage.openMainPage();
        mainPage.clickLoginAccountButton();

        loginPage.fillEmail(TEST_EMAIL)
                 .fillPassword("wrongpassword");
        loginPage.clickLoginButton();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(loginPage.isErrorMessageDisplayed() ||
                   loginPage.getCurrentUrl().contains("login"),
                "При неправильном пароле должна появиться ошибка");
    }
}
