package com.automationexercices.tests;

import com.automationexercices.drivers.GUIDriver;
import com.automationexercices.pages.SignupLoginPage;
import com.automationexercices.pages.SignupPage;
import com.automationexercices.pages.components.NavigationBarComponent;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterTest {


    //variables
    protected GUIDriver driver;
    String uniqueEmail = "test" + System.currentTimeMillis() + "@gmail.com";


    //tests
    @Test
    public void validSignUpTC() {
        new SignupLoginPage(driver).navigate()
                .enterSignupName("test")
                .enterSignupEmail(uniqueEmail)
                .clickSignupButton();
        new SignupPage(driver)
                .fillRegisterationForm(
                        "Mr",
                        "P@ssw0rd123",
                        "15",
                        "June",
                        "1998",
                        "Nour",
                        "Ahmed",
                        "Tech Solutions",
                        "123 Main Street",
                        "Apartment 5B",
                        "Canada",
                        "Ontario",
                        "Toronto",
                        "M5V 2T6",
                        "+201288445839"
                ).clickCreateAccountButton().verifyAccountCreated();
    }

    @Test
    public void verifyErrorMessageWhenAccountCreatedBefore() {
        new SignupLoginPage(driver).navigate()
                .enterSignupName("test")
                .enterSignupEmail(uniqueEmail)
                .clickSignupButton().verifyRegisterErrorMsg("Email Address already exist!");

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



