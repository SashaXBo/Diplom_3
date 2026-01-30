package com.stellarburgers.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class MainPage {

    private WebDriver driver;
    private WebDriverWait wait;


    private static final By bunsTabLocator = By.xpath("//span[contains(text(), 'Булки')]");
    private static final By saucesTabLocator = By.xpath("//span[contains(text(), 'Соусы')]");
    private static final By fillingsTabLocator = By.xpath("//span[contains(text(), 'Начинки')]");
    private static final By checkoutButtonLocator = By.xpath("//button[contains(text(), 'Оформить заказ')]");
    private static final By loginAccountButtonLocator = By.xpath("//button[contains(text(), 'Войти в аккаунт')] | " + "//button[contains(@class, 'button_button_type_primary')]");
    private static final By personalCabinetLocator = By.xpath("//p[contains(@class, 'AppHeader_header__linkText')] | " + "//p[contains(text(), 'Личный')] | " + "//button[contains(text(), 'Личный кабинет')] | " + "//a[contains(text(), 'Личный кабинет')]");
    private static final By constructorButtonLocator = By.xpath("//p[contains(text(), 'Конструктор')] | " + "//button[contains(text(), 'Конструктор')] | " + "//a[contains(text(), 'Конструктор')] | " + "//span[contains(text(), 'Конструктор')]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public MainPage openMainPage() {
        String baseUrl = "https://stellarburgers.education-services.ru";
        System.out.println("🌐 Открываю главную страницу: " + baseUrl);
        driver.navigate().to(baseUrl);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("✅ Главная страница загружена");
        return this;
    }

    public MainPage clickBunsTab() {
        safeClick(bunsTabLocator, "вкладка Булки");
        return this;
    }


    public MainPage clickSaucesTab() {
        safeClick(saucesTabLocator, "вкладка Соусы");
        return this;
    }

    public MainPage clickFillingsTab() {
        safeClick(fillingsTabLocator, "вкладка Начинки");
        return this;
    }

    public MainPage clickCheckoutButton() {
        safeClick(checkoutButtonLocator, "кнопка Оформить заказ");
        return this;
    }

    public MainPage clickLoginAccountButton() {
        safeClick(loginAccountButtonLocator, "кнопка Войти в аккаунт");
        return this;
    }

    public MainPage clickPersonalCabinetButton() {
        safeClick(personalCabinetLocator, "кнопка личного кабинета");
        return this;
    }

    public MainPage clickConstructorButton() {
        By constructorButtonLocator = By.xpath(
                "//p[contains(text(), 'Конструктор')] | " +  // ✅ НОВАЯ СТРОКА
                        "//button[contains(text(), 'Конструктор')] | " +
                        "//a[contains(text(), 'Конструктор')] | " +
                        "//span[contains(text(), 'Конструктор')]"
        );
        safeClick(constructorButtonLocator, "кнопка Конструктор");
        return this;
    }

    public MainPage clickLogo() {
        By logoLocator = By.xpath("//a[contains(@href, '/')] | " + "//img[contains(@src, 'logo')] | " + "//div[contains(@class, 'logo')]");
        safeClick(logoLocator, "логотип");
        return this;
    }

    public boolean isBunsTabVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(bunsTabLocator));
            System.out.println("✅ Вкладка Булки видима");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Вкладка Булки не видима");
            return false;
        }
    }

    public boolean isSaucesTabVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(saucesTabLocator));
            System.out.println("✅ Вкладка Соусы видима");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Вкладка Соусы не видима");
            return false;
        }
    }

    public boolean isFillingsTabVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(fillingsTabLocator));
            System.out.println("✅ Вкладка Начинки видима");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Вкладка Начинки не видима");
            return false;
        }
    }

    public String getCurrentUrl() {
        String currentUrl = driver.getCurrentUrl();
        System.out.println("🔗 Текущий URL: " + currentUrl);
        return currentUrl;
    }

    public boolean isLoginButtonVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginAccountButtonLocator));
            System.out.println("✅ Кнопка входа видима");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Кнопка входа не видима");
            return false;
        }
    }

    public boolean isPersonalCabinetButtonVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(personalCabinetLocator));
            System.out.println("✅ Кнопка личного кабинета видима");
            return true;
        } catch (Exception e) {
            System.out.println("❌ Кнопка личного кабинета не видима");
            return false;
        }
    }

    private void safeClick(By locator, String elementName) {
        System.out.println("🖱️ Кликаю: " + elementName);

        try {
            WebElement element = wait.until(
                    ExpectedConditions.presenceOfElementLocated(locator)
            );
            System.out.println("  ✓ Элемент найден");

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});",
                    element
            );
            System.out.println("  ✓ Проскроллил к элементу");

            Thread.sleep(300);

            wait.until(ExpectedConditions.elementToBeClickable(locator));
            System.out.println("  ✓ Элемент кликабельный");

            try {
                element.click();
                System.out.println("✅ Клик выполнен успешно (обычный клик)");

            } catch (org.openqa.selenium.ElementClickInterceptedException e) {
                System.out.println("  ⚠️ Обычный клик перехвачен, используем JavaScript");

                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].click();",
                        element
                );

                System.out.println("✅ Клик выполнен успешно (JavaScript клик)");
            }

        } catch (Exception e) {
            System.err.println("❌ ОШИБКА: Не удалось кликнуть на '" + elementName + "'");
            System.err.println("   Причина: " + e.getMessage());
            throw new RuntimeException(
                    "Не удалось кликнуть на '" + elementName + "': " + e.getMessage()
            );
        }
    }
}