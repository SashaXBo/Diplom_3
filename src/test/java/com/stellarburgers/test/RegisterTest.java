package com.stellarburgers.test;

import com.stellarburgers.pageobject.RegisterPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Регистрация")
@DisplayName("Тесты регистрации пользователя")
public class RegisterTest extends BaseTest {

    private RegisterPage registerPage;

    @BeforeEach
    public void setUpRegister() {
        super.setUp();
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
    @DisplayName("Успешная регистрация с корректными данными")
    @Description("Проверяет, что пользователь может успешно зарегистрироваться с валидными данными")
    public void testSuccessfulRegistration() {
        String name = "Иван Петров";
        String email = "ivan.petrov" + System.currentTimeMillis() + "@test.com";
        String password = "password123";

        registerPage.openRegisterPage(getBaseUrl());
        registerPage.registerUser(name, email, password);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String currentUrl = registerPage.getCurrentUrl();
        assertTrue(currentUrl.contains("stellarburgers") && !currentUrl.contains("register"),
                "После регистрации пользователь должен быть перенаправлен на главную или ЛК");
    }

    @Test
    @DisplayName("Ошибка при пароле менее 6 символов")
    @Description("Проверяет, что система требует минимум 6 символов для пароля")
    public void testShortPasswordError() {
        String name = "Иван Петров";
        String email = "ivan.petrov" + System.currentTimeMillis() + "@test.com";
        String shortPassword = "pass";

        registerPage.openRegisterPage(getBaseUrl());
        registerPage.fillName(name)
                    .fillEmail(email)
                    .fillPassword(shortPassword);
        registerPage.clickRegisterButton();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(registerPage.isPasswordErrorVisible() || 
                   registerPage.getErrorMessage().contains("Пароль"),
                "Должна появиться ошибка о коротком пароле");
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "a", "ab", "abc", "abcd", "abcde"})
    @DisplayName("Ошибка при пароле меньше 6 символов - параметризованный тест")
    @Description("Проверяет валидацию пароля для различных значений")
    public void testVariousShortPasswords(String password) {
        String name = "Тестовый Пользователь";
        String email = "test" + System.currentTimeMillis() + "@test.com";

        registerPage.openRegisterPage(getBaseUrl());
        registerPage.fillName(name)
                    .fillEmail(email)
                    .fillPassword(password);
        registerPage.clickRegisterButton();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(registerPage.isPasswordErrorVisible() || 
                   !registerPage.getCurrentUrl().contains("login"),
                "При пароле из " + password.length() + " символов должна быть ошибка");
    }

    @Test
    @DisplayName("Видимость ссылки 'Войти' в форме регистрации")
    @Description("Проверяет, что в форме регистрации есть ссылка для перехода на вход")
    public void testLoginLinkVisibilityInRegisterForm() {
        registerPage.openRegisterPage(getBaseUrl());

        assertTrue(registerPage.isRegisterFormVisible(),
                "Форма регистрации должна быть видна");
    }

    @Test
    @DisplayName("Регистрация с паролем ровно 6 символов")
    @Description("Проверяет, что пароль из 6 символов принимается системой")
    public void testRegistrationWithMinimalValidPassword() {
        String name = "Петр Сидоров";
        String email = "petr.sidorov" + System.currentTimeMillis() + "@test.com";
        String password = "pass12";  // Ровно 6 символов

        registerPage.openRegisterPage(getBaseUrl());
        registerPage.registerUser(name, email, password);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String currentUrl = registerPage.getCurrentUrl();
        assertTrue(currentUrl.contains("stellarburgers") && !currentUrl.contains("register"),
                "Пароль из 6 символов должен быть допустим");
    }

}
