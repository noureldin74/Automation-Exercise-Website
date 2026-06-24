package com.automationexercices.tests;

import com.automationexercices.drivers.GUIDriver;
import com.automationexercices.pages.*;
import com.automationexercices.pages.components.NavigationBarComponent;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class PaymentTest {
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
    public void addProductToCart() {                    //2
        new ProductsPage(driver)
                .navigate()
                .clickOnAddToCart("Blue Top")
                .validateItemAddedLabel("Your product has been added to cart.")
                .clickOnViewCart();

    }

    @Test(dependsOnMethods = {"addProductToCart", "registerNewAccount"})
    public void checkout() {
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

    @Test(dependsOnMethods = {"checkout", "addProductToCart", "registerNewAccount"})
    public void paymentTest() {
        new CheckoutPage(driver)
                .clickOnPlaceOrder()
                .fillCardInfo("test test",
                        "4111111111111111",
                        "123",
                        "12",
                        "2030")

                .verifyPaymentSuccessMessage("ORDER PLACED!");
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

