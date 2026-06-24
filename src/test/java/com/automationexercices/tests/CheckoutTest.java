package com.automationexercices.tests;

import com.automationexercices.drivers.GUIDriver;
import com.automationexercices.pages.CartPage;
import com.automationexercices.pages.ProductsPage;
import com.automationexercices.pages.SignupLoginPage;
import com.automationexercices.pages.SignupPage;
import com.automationexercices.pages.components.NavigationBarComponent;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class CheckoutTest {
    protected GUIDriver driver;
    String uniqueEmail = "test" + System.currentTimeMillis() + "@gmail.com";


    @Test
    public void registerNewAccount() {   //1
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
                        "Test",
                        "Test",
                        "Tech Solutions",
                        "123 Main Street",
                        "Apartment 5B",
                        "Canada",
                        "Ontario",
                        "Toronto",
                        "M5V 2T6",
                        "01234567899"
                ).clickCreateAccountButton().verifyAccountCreated();

    }

    @Test(dependsOnMethods = {"registerNewAccount"})
    public void addProductToCart() {        //2
        new ProductsPage(driver)
                .navigate()
                .clickOnAddToCart("Blue Top")
                .validateItemAddedLabel("Your product has been added to cart.")
                .clickOnViewCart();
    }

    @Test(dependsOnMethods = {"addProductToCart", "registerNewAccount"})
    public void checkout() {                                      //3
        new CartPage(driver)
                .clickOnProceedToCheckout()
                .verifyDeliveryAddress("Mr",
                        "Test",
                        "Test",
                        "Tech Solutions",
                        "123 Main Street",
                        "Apartment 5B",
                        "Toronto",
                        "Ontario",
                        "M5V 2T6",
                        "Canada",
                        "01234567899")
                .verifyBillingAddress(
                        "Mr",
                        "Test",
                        "Test",
                        "Tech Solutions",
                        "123 Main Street",
                        "Apartment 5B",
                        "Toronto",
                        "Ontario",
                        "M5V 2T6",
                        "Canada",
                        "01234567899");
    }


    //Configurations
    @BeforeClass                      // used before class bec I have a scenario
    public void setUp() {
        driver = new GUIDriver("chrome");
        new NavigationBarComponent(driver).navigate();
    }

    @AfterClass
    public void tearDown() {
        driver.quitDriver();
    }
}
