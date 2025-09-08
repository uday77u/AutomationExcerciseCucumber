package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AccountPage {
    WebDriver driver;

    public AccountPage(WebDriver driver) {
        this.driver = driver;
    }

    By createAccountBtn = By.xpath("//button[contains(text(),'Create Account')]");
    By accountCreatedMsg = By.xpath("//*[contains(text(),'ACCOUNT CREATED!')]");
    By continueBtn = By.xpath("//a[contains(text(),'Continue')]");
    By loggedInText = By.xpath("//*[contains(text(),'Logged in as')]");
    By deleteAccountBtn = By.xpath("//a[contains(text(),'Delete Account')]");
    By accountDeletedMsg = By.xpath("//*[contains(text(),'ACCOUNT DELETED!')]");

    public void clickCreateAccount() {
        driver.findElement(createAccountBtn).click();
    }

    public boolean isAccountCreatedVisible() {
        return driver.findElement(accountCreatedMsg).isDisplayed();
    }

    public void clickContinue() {
        driver.findElement(continueBtn).click();
    }

    public boolean isLoggedInVisible() {
        return driver.findElement(loggedInText).isDisplayed();
    }

    public void clickDeleteAccount() {
        driver.findElement(deleteAccountBtn).click();
    }

    public boolean isAccountDeletedVisible() {
        return driver.findElement(accountDeletedMsg).isDisplayed();
    }
}
