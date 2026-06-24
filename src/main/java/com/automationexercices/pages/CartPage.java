package com.automationexercices.pages;

import com.automationexercices.drivers.GUIDriver;
import com.automationexercices.utils.dataReader.PropertyReader;
import org.openqa.selenium.By;

public class CartPage {
    private GUIDriver driver;

    public CartPage(GUIDriver driver) {

        this.driver = driver;
    }

    //var
    private String cartEndpoint = "/view_cart";


    //locators
    private final By proceedToCheckoutButton = By.cssSelector(".col-sm-6 >a");

    // dynamic locators

    private By productName(String productName) {
        return By.xpath("(//h4  /a[.='" + productName + "'])[1]");
    }

    private By productPrice(String productName) {
        return By.xpath("(//h4  /a[.='" + productName + "'] //following::td[@class='cart_price'] /p)[1]");
    }

    private By productQuantity(String productName) {
        return By.xpath("(//h4  /a[.='" + productName + "'] //following::td[@class='cart_quantity'] /button)[1]");
    }

    private By productTotal(String productName) {
        return By.xpath("(//h4  /a[.='" + productName + "'] //following::td[@class='cart_total'] /p)[1]");
    }

    private By removeProductDL(String productName) {
        return By.xpath("(//h4  /a[.='" + productName + "'] //following::td[@class='cart_delete'] /a)[1]");
    }


    //actions
    public CartPage navigate() {
        driver.browser().navigateTo(PropertyReader.getProperty("baseUrlWeb") + cartEndpoint);
        return this;
    }

    public CartPage removeproduct(String pName) {
        driver.element().click(removeProductDL(pName));
        return this;
    }

    public CheckoutPage clickOnProceedToCheckout() {
        driver.element().click(proceedToCheckoutButton);
        return new CheckoutPage(driver);
    }
    //validations

    public CartPage verifyProductDetailsOnCart(String productName, String productPrice, String productQuantity, String productTotal) {
        String actualProductName = driver.element().getText(productName(productName));
        String actualProductPrice = driver.element().getText(productPrice(productName));
        String actualProductQuantity = driver.element().getText(productQuantity(productName));
        String actualProductTotal = driver.element().getText(productTotal(productName));
        driver.validation().Equals(actualProductName, productName, " Product Name is not matched");
        driver.validation().Equals(actualProductPrice, productPrice, " Product Price is not matched");
        driver.validation().Equals(actualProductQuantity, productQuantity, " Product Quantity is not matched");
        driver.validation().Equals(actualProductTotal, productTotal, " Product Total is not matched");
        return this;
    }

}
