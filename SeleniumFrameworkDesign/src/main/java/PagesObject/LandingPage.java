package PagesObject;

import PagesObject.AbstractComponents.AbstractComponents;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends AbstractComponents {

    WebDriver driver;

    public LandingPage(WebDriver driver)
    {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(id = "user-name")
    WebElement username;

    @FindBy(id = "password")
    WebElement password;

    @FindBy(id = "login-button")
    WebElement SubmitBtn;

    @FindBy(xpath = "//*[@data-test='error']")
    WebElement errorMsg;

    public void loginPage(String userId, String pass) throws InterruptedException {
        username.sendKeys(userId);
        password.sendKeys(pass);
        SubmitBtn.click();
        Thread.sleep(2000);
    }

    public void goTo()
    {
        driver.get("https://www.saucedemo.com/v1/index.html");
    }

    public String getErrormsg()
    {
        return errorMsg.getText();

    }



}
