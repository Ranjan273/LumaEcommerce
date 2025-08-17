package org.tests.stepDefinations;



import org.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class LoginStep {

    private WebDriver driver = Hooks.getDriver();
    private LoginPage loginPage = new LoginPage(driver);

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        loginPage.navigateTo("https://magento.softwaretestingboard.com/customer/account/login");
    }

    @When("the user enters valid {string} and {string}")
    public void the_user_enters_valid_username_and_password(String username, String password) {
        loginPage.enterUsername("ranjanjyoti273@gmail.com"); // Example credentials
        loginPage.enterPassword("Nisu@001!");
    }

    @When("clicks the login button")
    public void clicks_the_login_button() {
        loginPage.clickLoginButton();
    }

    @Then("the user should be redirected to the dashboard")
    public void the_user_should_be_redirected_to_the_dashboard() {
        Assertions.assertTrue(driver.getCurrentUrl().contains("/customer/account/"));
    }
}
