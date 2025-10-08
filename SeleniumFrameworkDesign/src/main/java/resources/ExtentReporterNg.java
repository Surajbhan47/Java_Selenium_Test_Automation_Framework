package resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNg {

    public static ExtentReports getReporterObject()
    {

        //ExtentReport and ExtentSparkReporter
        String filePath = "src/test/java/automationTesting/Reports" + "/index.html";
        ExtentSparkReporter reporter = new ExtentSparkReporter(filePath);
        reporter.config().setReportName("Web Automation Test");
        reporter.config().setDocumentTitle("TestingReport");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);
        extent.setSystemInfo("Tester", "Surajbhan Vishwakarma");

        return extent;

    }
}
