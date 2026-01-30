package com.stellarburgers.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;


    private static final By emailInputLocator = By.xpath("//input[@name='name' and @type='text']");
    private static final By passwordInputLocator = By.xpath("//input[@name='Пароль' and @type='password']");
    private static final By loginButtonLocator = By.xpath("//button[contains(text(), 'Войти')] | " + "//button[contains(@class, 'button_button_type_primary')]");
    private static final By registerLinkLocator = By.xpath("//a[contains(text(), 'Зарегистрироваться')] | " + "//span[contains(text(), 'Зарегистрироваться')]");
    private static final By loginFormLocator = By.xpath("//div[contains(@class, 'Auth_login')] | " + "//main[contains(@class, 'App_componentContainer')]//div[contains(@class, 'Auth')] | " + "//div[contains(@class, 'Auth')]");
    private static final By forgotPasswordLinkLocator = By.xpath("//a[@href='/forgot-password'] | " + "//a[contains(text(), 'Восстановить')] | " + "//a[contains(@class, 'Auth_link')] | " + "//*[contains(text(), 'Восстановить')] | " + "//span[contains(text(), 'Восстановить')]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public LoginPage fillEmail(String email) {
        System.out.println("✍️ Заполняю email: " + email);
        try {
            WebElement emailField = wait.until(
                    ExpectedConditions.presenceOfElementLocated(emailInputLocator)
            );
            emailField.clear();
            emailField.sendKeys(email);
            System.out.println("✅ Email заполнен");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при заполнении email: " + e.getMessage());
            throw new RuntimeException("Не удалось заполнить email: " + e.getMessage());
        }
        return this;
    }

    public LoginPage fillPassword(String password) {
        System.out.println("✍️ Заполняю пароль");
        try {
            WebElement passwordField = wait.until(
                    ExpectedConditions.presenceOfElementLocated(passwordInputLocator)
            );
            passwordField.clear();
            passwordField.sendKeys(password);
            System.out.println("✅ Пароль заполнен");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при заполнении пароля: " + e.getMessage());
            throw new RuntimeException("Не удалось заполнить пароль: " + e.getMessage());
        }
        return this;
    }

    public void clickLoginButton() {
        System.out.println("🖱️ Кликаю на кнопку Войти");
        try {
            WebElement loginButton = wait.until(
                    ExpectedConditions.elementToBeClickable(loginButtonLocator)
            );
            loginButton.click();
            System.out.println("✅ Кнопка Войти нажата");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при нажатии кнопки Войти: " + e.getMessage());
            throw new RuntimeException("Не удалось нажать кнопку Войти: " + e.getMessage());
        }
    }

    public void clickRegisterLink() {
        System.out.println("🖱️ Кликаю на ссылку Зарегистрироваться");
        try {
            WebElement registerLink = wait.until(
                    ExpectedConditions.elementToBeClickable(registerLinkLocator)
            );
            registerLink.click();
            System.out.println("✅ Ссылка Зарегистрироваться нажата");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при нажатии ссылки Зарегистрироваться: " + e.getMessage());
            throw new RuntimeException("Не удалось нажать ссылку Зарегистрироваться: " + e.getMessage());
        }
    }

    public void clickForgotPasswordLink() {
        System.out.println("🖱️ Кликаю на ссылку Восстановить пароль");
        try {
            Thread.sleep(500);

            WebElement forgotPasswordLink = wait.until(
                    ExpectedConditions.elementToBeClickable(forgotPasswordLinkLocator)
            );
            forgotPasswordLink.click();
            System.out.println("✅ Ссылка Восстановить пароль нажата");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при нажатии ссылки Восстановить пароль: " + e.getMessage());

            try {
                String pageSource = driver.getPageSource();
                System.out.println("🔍 Отладка:");
                if (pageSource.contains("forgot-password")) {
                    System.out.println("  ⚠️ На странице есть 'forgot-password'");
                }
                if (pageSource.contains("Восстановить")) {
                    System.out.println("  ⚠️ На странице есть текст 'Восстановить'");
                }
                if (pageSource.contains("Auth_link")) {
                    System.out.println("  ⚠️ На странице есть класс 'Auth_link'");
                }
                String currentUrl = driver.getCurrentUrl();
                System.out.println("  🔗 Текущий URL: " + currentUrl);
            } catch (Exception e2) {
                System.out.println("  ⚠️ Не удалось получить отладную информацию");
            }

            throw new RuntimeException("Не удалось нажать ссылку Восстановить пароль: " + e.getMessage());
        }
    }

    public boolean isEmailFieldVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(emailInputLocator));
            System.out.println("✅ Email поле видимо");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Email поле не видимо");
            return false;
        }
    }

    public boolean isPasswordFieldVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInputLocator));
            System.out.println("✅ Password поле видимо");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Password поле не видимо");
            return false;
        }
    }

    public boolean isLoginButtonVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginButtonLocator));
            System.out.println("✅ Кнопка Войти видима");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Кнопка Войти не видима");
            return false;
        }
    }

    public boolean isLoginFormVisible() {
        try {
            Thread.sleep(500);

            wait.until(ExpectedConditions.visibilityOfElementLocated(loginFormLocator));
            System.out.println("✅ Форма входа видима");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Форма входа не видима");

            try {
                String pageSource = driver.getPageSource();
                System.out.println("🔍 Отладка isLoginFormVisible:");
                if (pageSource.contains("Auth_login")) {
                    System.out.println("  ⚠️ На странице есть 'Auth_login'");
                }
                if (pageSource.contains("Auth")) {
                    System.out.println("  ⚠️ На странице есть 'Auth'");
                }
                String currentUrl = driver.getCurrentUrl();
                System.out.println("  🔗 Текущий URL: " + currentUrl);
            } catch (Exception e2) {
                System.out.println("  ⚠️ Не удалось получить отладную информацию");
            }

            return false;
        }
    }

    public boolean isForgotPasswordLinkVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(forgotPasswordLinkLocator));
            System.out.println("✅ Ссылка Восстановить пароль видима");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Ссылка Восстановить пароль не видима");
            return false;
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            By errorLocator = By.xpath("//p[contains(@class, 'error')] | " + "//div[contains(@class, 'error')] | " + "//span[contains(@class, 'error')]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(errorLocator));
            System.out.println("✅ Сообщение об ошибке видимо");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Сообщение об ошибке не видимо");
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            By errorLocator = By.xpath("//p[contains(@class, 'error')] | " + "//div[contains(@class, 'error')] | " + "//span[contains(@class, 'error')]");
            WebElement errorElement = driver.findElement(errorLocator);
            String errorText = errorElement.getText();
            System.out.println("❌ Ошибка: " + errorText);
            return errorText;
        } catch (Exception e) {
            System.out.println("⚠️ Не удалось получить текст ошибки");
            return "";
        }
    }

    // ========== ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ ==========

    /**
     * Выполняет вход с email и пароль
     */
    public void login(String email, String password) {
        System.out.println("\n======================================");
        System.out.println("🔐 ВХОД В АККАУНТ");
        System.out.println("======================================");

        fillEmail(email);
        fillPassword(password);
        clickLoginButton();

        // Даём странице время загрузиться после входа
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("======================================\n");
    }

    /**
     * ✅ Открывает страницу входа явно (через driver.get)
     * Используется когда обычная навигация не срабатывает
     */
    public void openLoginPage() {
        System.out.println("📄 Открываю страницу входа явно...");
        try {
            driver.get("https://stellarburgers.education-services.ru/login");

            // Даём странице время загрузиться
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("✅ Страница входа открыта");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при открытии страницы входа: " + e.getMessage());
            throw new RuntimeException("Не удалось открыть страницу входа: " + e.getMessage());
        }
    }

    /**
     * ✅ Открывает страницу восстановления пароля через ссылку
     * ВАЖНО: сначала загружает страницу входа, потом кликает на ссылку
     */
    public void openLoginPageVisForgotPassword() {
        System.out.println("🔄 Открываю страницу восстановления пароля");
        try {
            // 1. Сначала загружаем страницу входа
            System.out.println("📄 Загружаю страницу входа...");
            driver.get("https://stellarburgers.education-services.ru/login");

            // 2. Даём странице время загрузиться
            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // 3. Кликаем на ссылку восстановления пароля
            clickForgotPasswordLink();

            // 4. Даём странице время загрузиться после клика
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            System.out.println("✅ Страница восстановления пароля открыта");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при открытии страницы восстановления: " + e.getMessage());
            throw new RuntimeException("Не удалось открыть страницу восстановления: " + e.getMessage());
        }
    }

    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        System.out.println("🔗 Текущий URL: " + url);
        return url;
    }
}