package com.stellarburgers.test;

import com.stellarburgers.config.DriverConfig;
import com.stellarburgers.pageobject.MainPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.WebDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;


@Feature("Кроссбраузерное тестирование")
@DisplayName("Кроссбраузерные тесты")
public class CrossBrowserTest {

    private WebDriver driver;
    private MainPage mainPage;

    @ParameterizedTest(name = "Браузер: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Открытие главной страницы в разных браузерах")
    @Description("Проверяет, что главная страница загружается корректно в Chrome и Яндекс.Браузере")
    public void testOpenMainPageInDifferentBrowsers(String browserName) {

        initDriver(browserName);
        mainPage = new MainPage(driver);

        // Act
        mainPage.openMainPage();

        // Wait for page load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Assert
        assertTrue(mainPage.isLoginButtonVisible(),
                "На главной странице в " + browserName + " должна быть кнопка 'Войти в аккаунт'");
    }

    /**
     * Параметризованный тест: Видимость всех элементов в разных браузерах
     */
    @ParameterizedTest(name = "Браузер: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Видимость главных элементов в разных браузерах")
    @Description("Проверяет видимость кнопки входа и личного кабинета в разных браузерах")
    public void testElementsVisibilityInDifferentBrowsers(String browserName) {
        // Arrange
        initDriver(browserName);
        mainPage = new MainPage(driver);

        // Act
        mainPage.openMainPage();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Assert
        assertTrue(mainPage.isLoginButtonVisible(),
                "Кнопка 'Войти в аккаунт' должна быть видна в " + browserName);
        assertTrue(mainPage.isPersonalCabinetButtonVisible(),
                "Кнопка 'Личный кабинет' должна быть видна в " + browserName);
    }

    @ParameterizedTest(name = "Браузер: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Видимость разделов конструктора в разных браузерах")
    @Description("Проверяет видимость Булок, Соусов и Начинок в разных браузерах")
    public void testConstructorSectionsInDifferentBrowsers(String browserName) {
        initDriver(browserName);
        mainPage = new MainPage(driver);

        mainPage.openMainPage();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(mainPage.isBunsTabVisible(),
                "Раздел 'Булки' должен быть виден в " + browserName);
        assertTrue(mainPage.isSaucesTabVisible(),
                "Раздел 'Соусы' должен быть виден в " + browserName);
        assertTrue(mainPage.isFillingsTabVisible(),
                "Раздел 'Начинки' должен быть видна в " + browserName);
    }

    //Параметризованный тест: Переходы между разделами в разных браузерах
    @ParameterizedTest(name = "Браузер: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Навигация по разделам конструктора в разных браузерах")
    @Description("Проверяет переходы по разделам конструктора в Chrome и Яндекс.Браузере")
    public void testConstructorNavigationInDifferentBrowsers(String browserName) {

        initDriver(browserName);
        mainPage = new MainPage(driver);

        mainPage.openMainPage();
        mainPage.clickBunsTab();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        mainPage.clickSaucesTab();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        mainPage.clickFillingsTab();


        assertTrue(mainPage.isFillingsTabVisible(),
                "После переходов в " + browserName + " должна быть открыта вкладка 'Начинки'");
    }

    //Параметризованный тест: Видимость URL на разных браузерах
    @ParameterizedTest(name = "Браузер: {0}")
    @ValueSource(strings = {"chrome", "yandex"})
    @DisplayName("Правильность URL на разных браузерах")
    @Description("Проверяет, что URL содержит правильный домен в разных браузерах")
    public void testUrlConsistencyInDifferentBrowsers(String browserName) {
        initDriver(browserName);
        mainPage = new MainPage(driver);

        mainPage.openMainPage();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String currentUrl = mainPage.getCurrentUrl();
        assertTrue(currentUrl.contains("stellarburgers"),
                "URL в " + browserName + " должен содержать 'stellarburgers'");
        assertTrue(currentUrl.contains("https") || currentUrl.contains("http"),
                "URL в " + browserName + " должен содержать протокол");
    }

    private void initDriver(String browserName) {
        if ("chrome".equalsIgnoreCase(browserName)) {
            driver = DriverConfig.initChromeDriver();
        } else if ("yandex".equalsIgnoreCase(browserName)) {
            driver = DriverConfig.initYandexDriver();
        } else {
            throw new IllegalArgumentException("Неподдерживаемый браузер: " + browserName);
        }
    }

    // Закрывает браузер после теста
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
