package PagesObject;
import PagesObject.AbstractComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductCataloge extends AbstractComponents {

    WebDriver driver;

    public ProductCataloge(WebDriver driver)
    {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "(//*[contains(text(), 'ADD TO CART')])[3]")
    WebElement productCheckout;

    @FindBy(css = "#shopping_cart_container")
    WebElement viewCart;

    By waitBy = By.xpath("//*[contains(text(), 'REMOVE')]");


    public void selectProduct()
    {
        productCheckout.click();
        explicitWait(waitBy);
        viewCart.click();
    }


}
