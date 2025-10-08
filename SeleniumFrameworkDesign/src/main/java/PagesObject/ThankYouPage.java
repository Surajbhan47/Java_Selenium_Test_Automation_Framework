package PagesObject;

import PagesObject.AbstractComponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ThankYouPage extends AbstractComponents {

    WebDriver driver;

    public ThankYouPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = ".complete-header")
    WebElement actmsg;

    public boolean thankYouPage()
    {
        return actmsg.getText().equalsIgnoreCase("THANK YOU FOR YOUR ORDER");
    }

}


