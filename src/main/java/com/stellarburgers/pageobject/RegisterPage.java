package com.stellarburgers.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RegisterPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private static final By nameLocator = By.xpath("//label[contains(text(), 'Имя')]/following-sibling::input | " + "//form//input[1]");
    private static final By emailLocator = By.xpath("//label[contains(text(), 'Email')]/following-sibling::input | " + "//form//input[2]");
    private static final By passwordLocator = By.xpath("//label[contains(text(), 'Пароль')]/following-sibling::input | " + "//form//input[3]");
    private static final By registerButtonLocator = By.xpath("//button[contains(text(), 'Зарегистрироваться')] | " + "//button[@type='submit']");
    private static final By loginLinkLocator = By.xpath("//a[contains(text(), 'Войти')] | " + "//span[contains(text(), 'Войти')]");
    private static final By logoLocator = By.xpath("//a[@href='/']");
    private static final By registerFormLocator = By.xpath("//form");
    private static final By errorMessageLocator = By.xpath("//*[contains(@class, 'error')]");
    static final By loginFormLocator = By.xpath("//div[contains(@class, 'Auth_login')] | " + "//main[contains(@class, 'App_componentContainer')]//div[contains(@class, 'Auth')]");

public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public RegisterPage openRegisterPage(String baseUrl) {
        String url = baseUrl.endsWith("/") ? baseUrl + "register" : baseUrl + "/register";
        System.out.println("🌐 Открываю страницу регистрации: " + url);
        driver.navigate().to(url);

        System.out.println("⏳ Жду загрузки React приложения...");
        try {
            Thread.sleep(3000);  // Увеличено до 3 секунд
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("⏳ Жду видимости формы...");
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(registerFormLocator));
            System.out.println("✅ Страница регистрации загружена и форма видима");
        } catch (Exception e) {
            System.out.println("\n❌ КРИТИЧЕСКАЯ ОШИБКА: Форма регистрации не найдена!");
            System.out.println("━".repeat(60));
            System.out.println("📍 Текущий URL: " + driver.getCurrentUrl());
            System.out.println("📏 Размер окна: " + driver.manage().window().getSize());
            System.out.println("━".repeat(60));

            debugInputs();

            throw new RuntimeException("Форма регистрации не найдена на странице! " + e.getMessage());
        }

        return this;
    }

    public RegisterPage fillName(String name) {
        System.out.println("📝 Заполняю имя: " + name);
        try {
            WebElement field = wait.until(ExpectedConditions.presenceOfElementLocated(nameLocator));
            field.clear();
            field.sendKeys(name);
            System.out.println("✅ Имя заполнено");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при заполнении имени: " + e.getMessage());
            throw e;
        }
        return this;
    }

    public RegisterPage fillEmail(String email) {
        System.out.println("📝 Заполняю email: " + email);
        try {
            WebElement field = wait.until(ExpectedConditions.presenceOfElementLocated(emailLocator));
            field.clear();
            field.sendKeys(email);
            System.out.println("✅ Email заполнен");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при заполнении email: " + e.getMessage());
            debugInputs();
            throw e;
        }
        return this;
    }

    public RegisterPage fillPassword(String password) {
        System.out.println("📝 Заполняю пароль");
        try {
            WebElement field = wait.until(ExpectedConditions.presenceOfElementLocated(passwordLocator));
            field.clear();
            field.sendKeys(password);
            System.out.println("✅ Пароль заполнен");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при заполнении пароля: " + e.getMessage());
            throw e;
        }
        return this;
    }

    public RegisterPage clickRegisterButton() {
        System.out.println("🖱️ Кликаю на кнопку регистрации");
        try {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(registerButtonLocator));
            btn.click();
            System.out.println("✅ Кнопка регистрации нажата");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при клике на кнопку: " + e.getMessage());
            throw e;
        }
        return this;
    }

    public RegisterPage clickLogo() {
        System.out.println("🖱️ Кликаю на логотип");
        try {
            WebElement logo = wait.until(ExpectedConditions.elementToBeClickable(logoLocator));
            logo.click();
            System.out.println("✅ Логотип нажат");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при клике на логотип: " + e.getMessage());
            throw e;
        }
        return this;
    }

    public RegisterPage clickLoginLink() {
        System.out.println("🖱️ Кликаю на ссылку 'Войти'");
        try {
            WebElement link = wait.until(ExpectedConditions.elementToBeClickable(loginLinkLocator));
            link.click();
            System.out.println("✅ Ссылка входа нажата");
        } catch (Exception e) {
            System.err.println("❌ Ошибка при клике на ссылку входа: " + e.getMessage());
            throw e;
        }
        return this;
    }

    public boolean isLoginLinkVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginLinkLocator));
            System.out.println("✅ Ссылка входа видима");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Ссылка входа не видима");
            return false;
        }
    }

    public boolean isRegisterFormVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(registerFormLocator));
            System.out.println("✅ Форма регистрации видима");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Форма регистрации не видима");
            return false;
        }
    }

    public boolean isPasswordErrorVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageLocator));
            System.out.println("✅ Сообщение об ошибке видимо");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Сообщение об ошибке не видимо");
            return false;
        }
    }

    public String getCurrentUrl() {
        String url = driver.getCurrentUrl();
        System.out.println("📍 Текущий URL: " + url);
        return url;
    }

    public String getErrorMessage() {
        try {
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageLocator));
            String text = error.getText();
            System.out.println("⚠️ Текст ошибки: " + text);
            return text;
        } catch (Exception e) {
            System.out.println("❌ Не удалось получить текст ошибки");
            return "";
        }
    }

    public RegisterPage registerUser(String name, String email, String password) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("🚀 НАЧАЛО РЕГИСТРАЦИИ ПОЛЬЗОВАТЕЛЯ");
        System.out.println("=".repeat(60));

        fillName(name)
                .fillEmail(email)
                .fillPassword(password)
                .clickRegisterButton();

        System.out.println("=".repeat(60));
        System.out.println("🚀 РЕГИСТРАЦИЯ ЗАВЕРШЕНА");
        System.out.println("=".repeat(60) + "\n");

        return this;
    }

    public boolean isAllElementsVisible() {
        return isRegisterFormVisible() && isLoginLinkVisible();
    }


    private void debugInputs() {
        System.out.println("\n🔍 ОТЛАДКА: Все элементы на странице:");
        System.out.println("━".repeat(60));

        try {
            var allForms = driver.findElements(By.xpath("//form"));
            System.out.println("📋 Найдено форм: " + allForms.size());

            var allInputs = driver.findElements(By.xpath("//input"));
            System.out.println("📝 Найдено input полей: " + allInputs.size());
            for (int i = 0; i < allInputs.size(); i++) {
                WebElement input = allInputs.get(i);
                System.out.println("   [" + i + "] type='" + input.getAttribute("type") +
                        "' name='" + input.getAttribute("name") +
                        "' visible=" + input.isDisplayed());
            }

            var allLabels = driver.findElements(By.xpath("//label"));
            System.out.println("🏷️ Найдено label элементов: " + allLabels.size());
            for (int i = 0; i < allLabels.size(); i++) {
                WebElement label = allLabels.get(i);
                System.out.println("   [" + i + "] " + label.getText() +
                        " visible=" + label.isDisplayed());
            }
        } catch (Exception e) {
            System.out.println("❌ Ошибка при отладке: " + e.getMessage());
        }
        System.out.println("━".repeat(60) + "\n");
    }
}