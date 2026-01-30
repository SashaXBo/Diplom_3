package com.stellarburgers.config;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverConfig {

    public static final String BASE_URL = "https://stellarburgers.education-services.ru";

    public static WebDriver initChromeDriver() {
        WebDriverManager.chromedriver().setup();  // ✅ Скачает версию 142
        ChromeOptions options = new ChromeOptions();
        return new ChromeDriver(options);
    }

    public static WebDriver initYandexDriver() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();

        String yandexBrowserPath = getYandexBrowserPath();

        if (yandexBrowserPath == null || yandexBrowserPath.isEmpty()) {
            System.out.println("❌ Яндекс браузер не найден!");
            return initChromeDriver();
        }

        System.out.println("✅ Найден Яндекс браузер: " + yandexBrowserPath);
        options.setBinary(yandexBrowserPath);

        // ✅ КРИТИЧЕСКИЕ ОПЦИИ
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");

        // ✅ ДОПОЛНИТЕЛЬНЫЕ ОПЦИИ для совместимости
        options.addArguments("--disable-web-security");
        options.addArguments("--allow-running-insecure-content");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-plugins");
        options.addArguments("--disable-default-apps");
        options.addArguments("--disable-profile-guided-optimization");

        try {
            WebDriver driver = new ChromeDriver(options);
            Thread.sleep(2000);
            System.out.println("✅ Яндекс браузер запущен");
            return driver;

        } catch (Exception e) {
            System.out.println("❌ Ошибка: " + e.getMessage());
            return initChromeDriver();
        }
    }
    private static String getYandexBrowserPath() {
        String os = System.getProperty("os.name").toLowerCase();
        
        if (os.contains("win")) {
            return "C:\\Users\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe";
        } else if (os.contains("mac")) {
            return "/Applications/Yandex.app/Contents/MacOS/Yandex";
        } else if (os.contains("linux")) {
            return "/opt/yandex/browser/yandex-browser";
        }
        
        throw new RuntimeException("Яндекс.Браузер не найден для текущей ОС");
    }
}
