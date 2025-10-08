package automationTesting.stepdef;

import PagesObject.*;
import automationTesting.TestComponents.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;

import java.io.IOException;

public class StepDefination extends BaseTest {

    public LandingPage landingPage;
    @Given("User landed on the application page")
    public void User_landed_on_the_application_page() throws IOException {
       landingPage = landingPage();
    }

    @Given("user enters the {} and {}")
    public void userEntersTheAnd(String arg0, String arg1) throws InterruptedException {

        landingPage.loginPage(arg0, arg1);

    }

    @Then("user add the product into the cart")
    public void userAddTheProductIntoTheCart() {

        ProductCataloge checkProduct = new ProductCataloge(driver);
        checkProduct.selectProduct();

    }

    @Then("user verify the the added product and checkout")
    public void userVerifyTheTheAddedProductAndCheckout() {
        CheckoutPage checkout = new CheckoutPage(driver);
        boolean match = checkout.checkout();
        Assert.assertTrue(match);
        checkout.clickCheckout();

    }

    @Then("user fill the address and press continue")
    public void userFillTheAddressAndPressContinue() {

        Address sendAdd = new Address(driver);
        sendAdd.address("Surajbhan", "Vishwakarma", "400099");



    }

    @And("user verify and click finish")
    public void userVerifyAndClickFinish() {
        Address sendAdd = new Address(driver);
        boolean ch = sendAdd.checkHeader();
        Assert.assertTrue(ch);
        sendAdd.action();

    }

    @Then("user get message confirmation message")
    public void userGetMessage() throws InterruptedException {
        ThankYouPage page = new ThankYouPage(driver);
        boolean check = page.thankYouPage();
        Assert.assertTrue(check);
        Thread.sleep(5000);
        driver.close();
    }
}
