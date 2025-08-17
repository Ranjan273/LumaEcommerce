package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

    public class LoginPage {

        private WebDriver driver;

        // Element Locators using @FindBy
        @FindBy(id = "email")
        private WebElement usernameInput;

        @FindBy(id = "pass")
        private WebElement passwordInput;

        @FindBy(id = "send2")
        private WebElement loginButton;

        // Constructor
        public LoginPage(WebDriver driver) {
            this.driver = driver;
            PageFactory.initElements(driver, this);
        }

        // Page Actions
        public void enterUsername(String username) {
            usernameInput.sendKeys(username);
        }

        public void enterPassword(String password) {
            passwordInput.sendKeys(password);
        }

        public void clickLoginButton() {
            loginButton.click();
        }

        public void navigateTo(String url) {
            driver.get(url);
        }
    }

