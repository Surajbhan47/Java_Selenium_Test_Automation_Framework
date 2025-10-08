package automationTesting.test;

import PagesObject.LandingPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class StandaloneTest {

    public static void main(String[] args) throws InterruptedException {

        String product = "Sauce Labs Bolt T-Shirt";

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/v1/index.html");

        LandingPage landingPage = new LandingPage(driver);

        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        Thread.sleep(2000);

        driver.findElement(By.xpath("(//*[contains(text(), 'ADD TO CART')])[3]")).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(), 'REMOVE')]")));

        driver.findElement(By.cssSelector("#shopping_cart_container")).click();

        List <WebElement> cartItems =  driver.findElements(By.cssSelector(".inventory_item_name"));

        boolean match = cartItems.stream().anyMatch(cartItem-> cartItem.getText().equals("Sauce Labs Bolt T-Shirt") );
        Assert.assertTrue(match);

        driver.findElement(By.xpath("//*[contains(text(), 'CHECKOUT')]")).click();

        Actions a = new Actions(driver);
        a.sendKeys(driver.findElement(By.id("first-name")), "Firstname").build().perform();
        a.sendKeys(driver.findElement(By.id("last-name")), "Lastname").build().perform();
        a.sendKeys(driver.findElement(By.id("postal-code")), "400072").build().perform();

        driver.findElement(By.cssSelector(".btn_primary")).click();

        String actual = driver.findElement(By.cssSelector(".subheader")).getText();
        String expected = "Checkout: Overview";
        Assert.assertEquals(actual , expected);

        driver.findElement(By.cssSelector(".btn_action")).click();

        String actmsg = driver.findElement(By.cssSelector(".complete-header")).getText();
        Assert.assertTrue(actmsg.equalsIgnoreCase("THANK YOU FOR YOUR ORDER"));
        Thread.sleep(2000);
        driver.close();
    }
}
