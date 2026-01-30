package com.stellarburgers.test;

import com.stellarburgers.pageobject.MainPage;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Feature("Конструктор")
@DisplayName("Тесты раздела Конструктор")
public class ConstructorTest extends BaseTest {

    private MainPage mainPage;

    @BeforeEach
    public void setUpConstructor() {
        super.setUp();
        mainPage = new MainPage(driver);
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
    @DisplayName("Переход к разделу 'Булки'")
    @Description("Проверяет, что клик на 'Булки' показывает продукты этого раздела")
    public void testNavigationToBunsSection() {
        mainPage.openMainPage();
        mainPage.clickBunsTab();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(mainPage.isBunsTabVisible(),
                "Раздел 'Булки' должен быть видимым и активным");
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    @Description("Проверяет, что клик на 'Соусы' показывает продукты этого раздела")
    public void testNavigationToSaucesSection() {
        mainPage.openMainPage();
        mainPage.clickSaucesTab();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(mainPage.isSaucesTabVisible(),
                "Раздел 'Соусы' должен быть видимым и активным");
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    @Description("Проверяет, что клик на 'Начинки' показывает продукты этого раздела")
    public void testNavigationToFillingsSection() {
        mainPage.openMainPage();
        mainPage.clickFillingsTab();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(mainPage.isFillingsTabVisible(),
                "Раздел 'Начинки' должен быть видимым и активным");
    }

    @Test
    @DisplayName("Видимость всех разделов конструктора")
    @Description("Проверяет, что на главной странице видны все три раздела")
    public void testAllConstructorSectionsVisibility() {
        mainPage.openMainPage();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        assertTrue(mainPage.isBunsTabVisible(),
                "Раздел 'Булки' должен быть видимым");
        assertTrue(mainPage.isSaucesTabVisible(),
                "Раздел 'Соусы' должен быть видимым");
        assertTrue(mainPage.isFillingsTabVisible(),
                "Раздел 'Начинки' должен быть видимым");
    }

    @Test
    @DisplayName("Последовательные переходы между разделами")
    @Description("Проверяет переходы: Булки → Соусы → Начинки → Булки")
    public void testSequentialSectionNavigation() {
        mainPage.openMainPage();

        mainPage.clickBunsTab();
        assertTrue(mainPage.isBunsTabVisible(), "Булки должны быть активны");

        try { Thread.sleep(500); } catch (InterruptedException e) { }

        mainPage.clickSaucesTab();
        assertTrue(mainPage.isSaucesTabVisible(), "Соусы должны быть активны");

        try { Thread.sleep(500); } catch (InterruptedException e) { }

        mainPage.clickFillingsTab();
        assertTrue(mainPage.isFillingsTabVisible(), "Начинки должны быть активны");

        try { Thread.sleep(500); } catch (InterruptedException e) { }

        mainPage.clickBunsTab();
        assertTrue(mainPage.isBunsTabVisible(), "Булки должны быть активны снова");
    }
}
