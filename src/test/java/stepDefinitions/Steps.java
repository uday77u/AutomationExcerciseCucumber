package stepDefinitions;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;
import pageObjects.*;

public class Steps {
    WebDriver driver;
    HomePage homePage;
    SignupPage signupPage;
    AccountPage accountPage;

    @Given("User launches the browser")
    public void user_launches_the_browser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        homePage = new HomePage(driver);
        signupPage = new SignupPage(driver);
        accountPage = new AccountPage(driver);
    }

    @When("User navigates to url {string}")
    public void user_navigates_to_url(String url) {
        driver.get(url);
    }

    @Then("Verify that home page is visible successfully")
    public void verify_that_home_page_is_visible_successfully() {
        Assert.assertEquals("Automation Exercise", homePage.getTitle());
    }

    @When("User clicks on {string} button")
    public void user_clicks_on_button(String button) {
        if (button.equals("Signup / Login")) {
            homePage.clickSignupLogin();
        } else if (button.equals("Continue")) {
            accountPage.clickContinue();
        } else if (button.equals("Delete Account")) {
            accountPage.clickDeleteAccount();
        }
    }

    @Then("Verify {string} is visible")
    public void verify_is_visible(String text) {
        if (text.equals("New User Signup!")) {
            Assert.assertTrue(signupPage.isAccountInfoVisible()); // adjust locator
        }
    }

    @When("User enters name and email address")
    public void user_enters_name_and_email_address() {
        signupPage.enterNameAndEmail("John Doe", "john" + System.currentTimeMillis() + "@test.com");
    }

    @When("User clicks {string} button")
    public void user_clicks_button(String button) {
        if (button.equals("Signup")) {
            signupPage.clickSignupButton();
        } else if (button.equals("Create Account")) {
            accountPage.clickCreateAccount();
        }
    }

    @Then("Verify that {string} is visible")
    public void verify_that_is_visible(String message) {
        switch (message) {
            case "ENTER ACCOUNT INFORMATION":
                Assert.assertTrue(signupPage.isAccountInfoVisible());
                break;
            case "ACCOUNT CREATED!":
                Assert.assertTrue(accountPage.isAccountCreatedVisible());
                break;
            case "Logged in as username":
                Assert.assertTrue(accountPage.isLoggedInVisible());
                break;
            case "ACCOUNT DELETED!":
                Assert.assertTrue(accountPage.isAccountDeletedVisible());
                break;
        }
    }

    @When("User fills details: Title, Name, Email, Password, Date of birth")
    public void user_fills_basic_details() {
        signupPage.fillBasicDetails();
    }
}
