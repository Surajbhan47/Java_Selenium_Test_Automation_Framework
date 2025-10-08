package PagesObject;

import PagesObject.AbstractComponents.AbstractComponents;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Address extends AbstractComponents {

    WebDriver driver;

    public Address(WebDriver driver)
    {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(id = "first-name")
    WebElement fName;

    @FindBy(id = "last-name")
    WebElement lName;

    @FindBy(id = "postal-code")
    WebElement postalCode;

    @FindBy(css = ".subheader")
    WebElement actualTxt;

    String clickLoc = ".btn_primary";
    String clk = ".btn_action";



    public void address(String firstname, String lastname, String postalpin)
    {
        fName.sendKeys(firstname);
        lName.sendKeys(lastname);
        postalCode.sendKeys(postalpin);
        click(clickLoc);
    }

    public boolean checkHeader()
    {
        String actual = actualTxt.getText();
        return actual.equalsIgnoreCase("Checkout: Overview");
    }

    public void action()
    {
        click(clk);
    }

}
