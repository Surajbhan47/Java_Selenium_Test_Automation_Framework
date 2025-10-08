package cucumber;


import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/cucumber",
        glue = "automationTesting.stepdef", monochrome = true, plugin = {"html: results/cucumber.html"})
public class runner extends AbstractTestNGCucumberTests {


}
