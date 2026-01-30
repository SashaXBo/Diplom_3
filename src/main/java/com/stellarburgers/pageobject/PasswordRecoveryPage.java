package com.stellarburgers.pageobject;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PasswordRecoveryPage extends BasePage {

    private static final By EMAIL_INPUT = By.xpath("//input[@type='email']");
    private static final By RESTORE_BUTTON = By.xpath("//button[contains(text(), 'Восстановить')]");
    private static final By LOGIN_LINK = By.xpath("//a[contains(text(), 'Войти')]");

    public PasswordRecoveryPage(WebDriver driver) {
        super(driver);
    }

    @Step("Вводу email {email} для восстановления")
    public void enterEmail(String email) {
        sendKeys(EMAIL_INPUT, email);
    }

    @Step("Кликаю на кнопку 'Восстановить'")
    public void clickRestoreButton() {
        click(RESTORE_BUTTON);
    }

    @Step("Кликаю на ссылку 'Войти'")
    public void clickLoginLink() {
        click(LOGIN_LINK);
    }

    @Step("Проверяю видимость поля email")
    public boolean isEmailFieldVisible() {
        return isElementPresent(EMAIL_INPUT);
    }

    @Step("Проверяю видимость кнопки 'Восстановить'")
    public boolean isRestoreButtonVisible() {
        return isElementPresent(RESTORE_BUTTON);
    }
}
