package automationTesting.test;

import PagesObject.*;
import automationTesting.TestComponents.BaseTest;
import automationTesting.TestComponents.Retry;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;


public class ProductPurchaseTest extends BaseTest {

    @Test(dataProvider = "getData", groups = {"mainTest"}, retryAnalyzer = Retry.class)
    public void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException {

        String product = "Sauce Labs Bolt T-Shirt";

        LandingPage landingPage = landingPage();

        landingPage.loginPage(input.get("username"), input.get("pass"));

        ProductCataloge checkProduct = new ProductCataloge(driver);
        checkProduct.selectProduct();

        CheckoutPage checkout = new CheckoutPage(driver);
        boolean match = checkout.checkout();
        Assert.assertTrue(match);
        checkout.clickCheckout();

        Address sendAdd = new Address(driver);
        sendAdd.address("Surajbhan", "Vishwakarma", "400099");
        boolean ch = sendAdd.checkHeader();
        Assert.assertTrue(ch);
        sendAdd.action();

        ThankYouPage page = new ThankYouPage(driver);
        boolean check = page.thankYouPage();
        Assert.assertTrue(check);

    }

    @DataProvider
    public Object[][] getData() throws IOException {
//        HashMap<String, String> map = new HashMap<String, String>();
//        map.put("username", "standard_user");
//        map.put("pass", "secret_sauce");
//
//        HashMap<String, String> map1 = new HashMap<String, String>();
//        map1.put("username", "locked_out_user");
//        map1.put("pass", "secret_sauce");
//
//        HashMap<String, String> map2 = new HashMap<String, String>();
//        map2.put("username", "performance_glitch_user");
//        map2.put("pass", "secret_sauce");

        List<HashMap<String, String>> data = readjsondata("src/test/java/automationTesting/data/testdata.json");


//        return new Object[][] {{map}, {map1},{map2}};

        return new Object[][] {{data.get(0)}, {data.get(1)}};
    }

}
