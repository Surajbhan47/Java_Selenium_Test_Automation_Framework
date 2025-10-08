package automationTesting.test;

import PagesObject.*;
import automationTesting.TestComponents.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;


public class ErrorValidation extends BaseTest {

    @Test(groups = {"ErrorTest"})
    public void submitOrder() throws InterruptedException, IOException {

        String product = "Sauce Labs Bolt T-Shirt";

        LandingPage landingPage = landingPage();

        landingPage.loginPage("standard", "secret_sauce");

        Assert.assertEquals(landingPage.getErrormsg(), "Epic sadface: Username and password do not match any user in this service");

    }

    @Test(dependsOnMethods = {"submitOrder"})
    public void OrderTestCheck() throws InterruptedException, IOException {

        String product = "Sauce Labs Bolt T-Shirt";

        LandingPage landingPage = landingPage();

        landingPage.loginPage("standard_user", "secret_sauce");

        ProductCataloge checkProduct = new ProductCataloge(driver);
        checkProduct.selectProduct();

        CheckoutPage checkout = new CheckoutPage(driver);
        boolean match = checkout.checkout();
        Assert.assertTrue(match);
        checkout.clickCheckout();


    }

}
