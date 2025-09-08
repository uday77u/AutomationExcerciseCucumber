package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SignupPage {
    WebDriver driver;

    public SignupPage(WebDriver driver) {
        this.driver = driver;
    }

    By nameField = By.name("name");
    By emailField = By.xpath("//input[@data-qa='signup-email']");
    By signupBtn = By.xpath("//button[contains(text(),'Signup')]");
    By accountInfoHeader = By.xpath("//*[contains(text(),'ENTER ACCOUNT INFORMATION')]");

    public void enterNameAndEmail(String name, String email) {
        driver.findElement(nameField).sendKeys(name);
        driver.findElement(emailField).sendKeys(email);
    }

    public void clickSignupButton() {
        driver.findElement(signupBtn).click();
    }

    public boolean isAccountInfoVisible() {
        return driver.findElement(accountInfoHeader).isDisplayed();
    }

    // Example fields – update IDs/names as per your HTML
    By password = By.id("password");
    By days = By.id("days");
    By months = By.id("months");
    By years = By.id("years");

    public void fillBasicDetails() {
        driver.findElement(password).sendKeys("Password123");
        driver.findElement(days).sendKeys("10");
        driver.findElement(months).sendKeys("May");
        driver.findElement(years).sendKeys("1990");
    }
}
