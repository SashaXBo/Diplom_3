package com.stellarburgers.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

/**
 * Page Object для личного кабинета
 */
public class PersonalCabinetPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By logoutButton = By.xpath("//button[contains(text(), 'Выйти')]");
    private final By profileTab = By.xpath("//a[contains(text(), 'Профиль')]");
    private final By ordersHistoryTab = By.xpath("//a[contains(text(), 'История заказов')]");
    private final By constructorLink = By.xpath("//a[contains(text(), 'Конструктор')]");
    private final By logo = By.xpath("//div[@class='AppHeader_header__logo__29Bf8']");

    public PersonalCabinetPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickLogoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutButton)).click();
    }

    public void clickConstructorLink() {
        wait.until(ExpectedConditions.elementToBeClickable(constructorLink)).click();
    }

    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    public boolean isLogoutButtonVisible() {
        return driver.findElement(logoutButton).isDisplayed();
    }

    public boolean isConstructorLinkVisible() {
        return driver.findElement(constructorLink).isDisplayed();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public PersonalCabinetPage waitForPageLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(logoutButton));
        return this;
    }
}
