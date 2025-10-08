package automationTesting.TestComponents;

import PagesObject.LandingPage;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BaseTest {

    public WebDriver driver;

    public WebDriver initializedriver() throws IOException {
        Properties prop = new Properties();
        FileInputStream file = new FileInputStream("src/main/java/resources/GlobalData.properties");
        prop.load(file);

        String browserName =  System.getProperty("browser")!=null ? System.getProperty("browser"): prop.getProperty("browser");

//        String browserName = prop.getProperty("browser");

        if(browserName.contains("chrome"))
        {
            ChromeOptions options = new ChromeOptions();
            if(browserName.contains("headless")){
                options.addArguments("headless");
            }

            driver = new ChromeDriver(options);
            driver.manage().window().setSize(new Dimension(1440, 900));

        }
        else if (browserName.equalsIgnoreCase("Edge"))
        {
            driver = new EdgeDriver();
        }
        else if (browserName.equalsIgnoreCase("firefox"))
        {
           driver = new FirefoxDriver();
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        return driver;
    }

    public LandingPage landingPage() throws IOException {
        driver = initializedriver();

        LandingPage landingPage = new LandingPage(driver);
        landingPage.goTo();

        return landingPage;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() throws InterruptedException {
        Thread.sleep(1000);
        driver.close();
    }

    public List<HashMap<String, String>> readjsondata(String FilePath) throws IOException {

        //Read Json to string
        String Jsoncontent = FileUtils.readFileToString(new File(FilePath), StandardCharsets.UTF_8);

        //string to HasMap
        ObjectMapper mapper = new ObjectMapper();

        List<HashMap<String, String>> data = mapper.readValue(Jsoncontent, new TypeReference<List<HashMap<String, String>>>() {
        });

        return data;

    }

    public String getScreenshot(String TestcaseName, WebDriver driver) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        File file = new File("src/test/java/automationTesting/Reports/"+ TestcaseName + ".png");
        FileUtils.copyFile(source, file);
        return "src/test/java/automationTesting/Reports/"+ TestcaseName + ".png";

    }


}
