package com.automationexercices.pages;

import com.automationexercices.drivers.GUIDriver;
import com.automationexercices.pages.components.NavigationBarComponent;
import org.openqa.selenium.By;

public class SignupLoginPage {
    public NavigationBarComponent navigationBar;
    final GUIDriver driver;

    public SignupLoginPage(GUIDriver driver) {
        this.driver = driver;
        this.navigationBar = new NavigationBarComponent(driver);
    }

    // locator
    private final By loginEmail = By.cssSelector("[data-qa=\"login-email\"]");
    private final By loginPassword = By.cssSelector("[data-qa=\"login-password\"]");
    private final By loginButton = By.cssSelector("[data-qa=\"login-button\"]");
    private final By signupName = By.cssSelector("[data-qa=\"signup-name\"]");
    private final By signupEmail = By.cssSelector("[data-qa=\"signup-email\"]");
    private final By signupButton = By.cssSelector("[data-qa=\"signup-button\"]");
    private final By signupLabel = By.cssSelector(".signup-form > h2");
    private final By loginError = By.cssSelector(".login-form  p");
    private final By registerError = By.cssSelector(".signup-form p");


    // actions
    public SignupLoginPage navigate() {
        driver.browser().navigateTo("https://automationexercise.com/login");
        return this;
    }

    public SignupLoginPage enterLoginEmail(String email) {
        driver.element().type(loginEmail, email);
        return this;
    }

    public SignupLoginPage enterLoginPassword(String password) {
        driver.element().type(loginPassword, password);
        return this;
    }

    public SignupLoginPage clickLoginButton() {
        driver.element().click(loginButton);
        return this;
    }

    public SignupLoginPage enterSignupName(String name) {
        driver.element().type(signupName, name);
        return this;
    }

    public SignupLoginPage enterSignupEmail(String email) {
        driver.element().type(signupEmail, email);
        return this;
    }

    public SignupLoginPage clickSignupButton() {
        driver.element().click(signupButton);
        return new SignupLoginPage(driver);
    }

    // validations
    public SignupLoginPage verifyNewUserSignupVisible() {
        driver.verification().isElementVisible(signupLabel);
        return this;
    }

    public SignupLoginPage verifyLoginErrorMsg(String errorExpected) {
        String errorActual = driver.element().getText(loginError);
        driver.verification().Equals(errorActual, errorExpected, "Login error message is not as expected");
        return this;
    }

    public SignupLoginPage verifyRegisterErrorMsg(String errorExpected) {
        String errorActual = driver.element().getText(registerError);
        driver.verification().Equals(errorActual, errorExpected, "Register error message is not as expected");
        return this;
    }


}
