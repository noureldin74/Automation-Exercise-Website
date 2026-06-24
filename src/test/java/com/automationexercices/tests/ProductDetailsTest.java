package com.automationexercices.tests;

import com.automationexercices.drivers.GUIDriver;
import com.automationexercices.pages.ProductsPage;
import com.automationexercices.pages.components.NavigationBarComponent;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductDetailsTest {
    // variables
    protected GUIDriver driver;

    // tests
    @Test
    public void verifyProductDetailsTCWithoutLogin() {
        new ProductsPage(driver)
                .navigate()
                .clickOnViewProduct("Blue Top")
                .verifyProductDetails("Blue Top", "Rs. 500");
    }

    @Test
    public void verifyReviewMessageTCWithoutLogin() {
        new ProductsPage(driver)
                .navigate()
                .clickOnViewProduct("Blue Top")
                .addReview("test", "test@gmail.com", "test review")
                .verifyReviewMsg("Thank you for your review.");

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
