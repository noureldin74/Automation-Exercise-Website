package com.automationexercices.tests;

import com.automationexercices.drivers.GUIDriver;
import com.automationexercices.pages.SignupLoginPage;
import com.automationexercices.pages.components.NavigationBarComponent;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest {


    //variables
    protected GUIDriver driver;

    //test
    @Test
    public void validLoginTC() {
        new SignupLoginPage(driver).navigate()
                .enterLoginEmail("test123f@gmail.com")
                .enterLoginPassword("test123")
                .clickLoginButton();
    }

    @Test
    public void inValidLoginUsingInvalidEmailTC() {
        new SignupLoginPage(driver).navigate()
                .enterLoginEmail("InvalidEmail@gmail.com")
                .enterLoginPassword("test123")
                .clickLoginButton().verifyLoginErrorMsg("Your email or password is incorrect!");
    }

    @Test
    public void inValidLoginUsingInvalidPasswordTC() {
        new SignupLoginPage(driver).navigate()
                .enterLoginEmail("test123f@gmail.com")
                .enterLoginPassword("test")
                .clickLoginButton()
                .verifyLoginErrorMsg("Your email or password is incorrect!");
    }

    //configurations

    @BeforeMethod
    public void setUp() {
        driver = new GUIDriver("chrome");
        new NavigationBarComponent(driver).navigate();
    }

    @AfterMethod
    public void tearDown() {
        driver.quitDriver();
    }
}
