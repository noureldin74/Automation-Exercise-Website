package com.automationexercices.tests;

import com.automationexercices.drivers.GUIDriver;
import com.automationexercices.pages.ProductsPage;
import com.automationexercices.pages.components.NavigationBarComponent;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class CartTest {
    protected GUIDriver driver;


    @Test
    public void verifyProductDetailsOnCartWithoutLogin() {
        new ProductsPage(driver)
                .navigate()
                .clickOnAddToCart("Blue Top")
                .validateItemAddedLabel("Your product has been added to cart.")
                .clickOnViewCart()
                .verifyProductDetailsOnCart("Blue Top", "Rs. 500", "1", "Rs. 500");
    }

    //Configurations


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
