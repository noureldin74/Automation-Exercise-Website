package com.automationexercices.tests;

import com.automationexercices.drivers.GUIDriver;
import com.automationexercices.pages.ProductsPage;
import com.automationexercices.pages.components.NavigationBarComponent;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductsTest {

    //variables
    protected GUIDriver driver;


    //tests
    @Test
    public void searchForProductWithoutLogin() {
        new ProductsPage(driver).navigate()
                .searchProduct("Blue Top")
                .validateProductDetails("Blue Top", "Rs. 500");
    }

    @Test
    public void addProductToCartWithoutLogin() {
        new ProductsPage(driver)
                .navigate()
                .clickOnAddToCart("Blue Top")
                .validateItemAddedLabel("Your product has been added to cart.");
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
