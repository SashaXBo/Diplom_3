package com.stellarburgers.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PersonalAccountPage extends BasePage {

    private static final By PROFILE_TAB = By.xpath("//a[contains(text(), 'Профиль')]");
    private static final By ORDERS_TAB = By.xpath("//a[contains(text(), 'История заказов')]");
    private static final By LOGOUT_BUTTON = By.xpath("//button[contains(text(), 'Выход')]");
    private static final By CONSTRUCTOR_BUTTON = By.xpath("//a[contains(text(), 'Конструктор')]");
    private static final By LOGO = By.xpath("//a[contains(@href, '/')]//img");
    private static final By USER_EMAIL = By.xpath("//input[@name='email']");

    public PersonalAccountPage(WebDriver driver) {
        super(driver);
    }

    @Step("Кликаю на вкладку 'Профиль'")
    public void clickProfileTab() {
        click(PROFILE_TAB);
    }

    @Step("Кликаю на вкладку 'История заказов'")
    public void clickOrdersTab() {
        click(ORDERS_TAB);
    }

    @Step("Кликаю на кнопку 'Выход'")
    public void clickLogoutButton() {
        click(LOGOUT_BUTTON);
        waitForPageLoad();
    }

    @Step("Кликаю на 'Конструктор' в личном кабинете")
    public void clickConstructorButton() {
        click(CONSTRUCTOR_BUTTON);
        waitForPageLoad();
    }

    @Step("Кликаю на логотип Stellar Burgers")
    public void clickLogo() {
        click(LOGO);
        waitForPageLoad();
    }

    @Step("Проверяю видимость вкладки 'Профиль'")
    public boolean isProfileTabVisible() {
        return isElementPresent(PROFILE_TAB);
    }

    @Step("Проверяю видимость вкладки 'История заказов'")
    public boolean isOrdersTabVisible() {
        return isElementPresent(ORDERS_TAB);
    }

    @Step("Проверяю видимость кнопки 'Выход'")
    public boolean isLogoutButtonVisible() {
        return isElementPresent(LOGOUT_BUTTON);
    }

    @Step("Проверяю видимость кнопки 'Конструктор'")
    public boolean isConstructorButtonVisible() {
        return isElementPresent(CONSTRUCTOR_BUTTON);
    }

    @Step("Получаю email пользователя")
    public String getUserEmail() {
        return getText(USER_EMAIL);
    }
}
