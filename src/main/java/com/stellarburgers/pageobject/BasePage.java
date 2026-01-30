package com.stellarburgers.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BasePage {
    protected WebDriver driver;
    private static final String BASE_URL = "https://stellarburgers.education-services.ru/";

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открываю главную страницу")
    public void openMainPage() {
        driver.get(BASE_URL);
        waitForPageLoad();
    }

    @Step("Жду загрузки страницы")
    public void waitForPageLoad() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Step("Проверяю наличие элемента {locator}")
    public boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Ищу элемент по локатору {locator}")
    protected org.openqa.selenium.WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    @Step("Клик по элементу {locator}")
    public void click(By locator) {
        findElement(locator).click();
        waitForPageLoad();
    }

    @Step("Ввожу текст {text} в элемент {locator}")
    public void sendKeys(By locator, String text) {
        findElement(locator).sendKeys(text);
    }

    @Step("Очищаю поле {locator}")
    public void clearField(By locator) {
        findElement(locator).clear();
    }

    @Step("Получаю текст из элемента {locator}")
    public String getText(By locator) {
        return findElement(locator).getText();
    }
}
