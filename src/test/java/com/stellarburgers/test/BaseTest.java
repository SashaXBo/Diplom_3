package com.stellarburgers.test;

import com.stellarburgers.config.DriverConfig;
import io.qameta.allure.Step;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

import java.util.Set;

/**
 * Базовый класс для всех тестов
 * ГАРАНТИРУЕТ закрытие браузера после каждого теста
 */
public class BaseTest {

    protected WebDriver driver;

    /**
     * @BeforeEach - вызывается ДО каждого теста
     * Инициализирует браузер
     */
    @BeforeEach
    public void setUp() {
        System.out.println("\n========== ОТКРЫТИЕ БРАУЗЕРА ==========");
        initChrome();
        System.out.println("✅ Браузер готов к тестированию\n");
    }

    /**
     * @AfterEach - вызывается ПОСЛЕ каждого теста
     * ГАРАНТИРУЕТ закрытие браузера
     *
     * Вызывается ВСЕГДА, даже если:
     * - Тест успешен
     * - Тест упал
     * - Выброшено исключение
     */
    @AfterEach
    public void tearDown() {
        // Закрываем все пустые вкладки
        try {
            Set<String> windowHandles = driver.getWindowHandles();
            for (String handle : windowHandles) {
                driver.switchTo().window(handle);
                String url = driver.getCurrentUrl();

                // Закрываем пустые: data:, или about:blank
                if (url.equals("data:,") || url.isEmpty() || url.equals("about:blank")) {
                    driver.close();
                }
            }

            // Переходим на первую вкладку если осталась
            if (!driver.getWindowHandles().isEmpty()) {
                driver.switchTo().window(driver.getWindowHandles().iterator().next());
            }
        } catch (Exception e) {
            System.out.println("⚠️ Ошибка при закрытии вкладок");
        }

        // Теперь закрываем браузер
        if (driver != null) {
            driver.quit();
        }
    }


    private void closeBrowser() {
        try {
            if (driver != null) {
                System.out.println("🔄 Закрываю браузер...");

                // ✅ driver.quit() закрывает ВСЕ окна и завершает сессию
                driver.quit();

                // ✅ Обнуляем reference для очистки памяти
                driver = null;

                System.out.println("✅ Браузер успешно закрыт");
            } else {
                System.out.println("⚠️ driver == null, браузер не был открыт");
            }
        } catch (Exception e) {
            System.err.println("❌ Ошибка при закрытии браузера: " + e.getMessage());
            e.printStackTrace();

            // Пытаемся закрыть насильно
            try {
                if (driver != null) {
                    System.out.println("⚠️ Повторная попытка закрытия браузера...");
                    driver.quit();
                    driver = null;
                    System.out.println("✅ Браузер закрыт (повторная попытка)");
                }
            } catch (Exception ex) {
                System.err.println("🔴 Не удалось закрыть браузер: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }

    /**
     * Инициализирует Chrome браузер
     */
    @Step("Инициализирую Chrome браузер")
    protected void initChrome() {
        System.out.println("🌐 Инициализирую Chrome браузер...");
        driver = DriverConfig.initChromeDriver();
        System.out.println("✅ Chrome инициализирован");
    }

    /**
     * Инициализирует Яндекс.Браузер
     */
    @Step("Инициализирую Яндекс.Браузер")
    protected void initYandex() {
        System.out.println("🌐 Инициализирую Яндекс.Браузер...");
        driver = DriverConfig.initYandexDriver();
        System.out.println("✅ Яндекс.Браузер инициализирован");
    }

    /**
     * Получает базовый URL для тестов
     */
    protected String getBaseUrl() {
        return DriverConfig.BASE_URL;
    }
}