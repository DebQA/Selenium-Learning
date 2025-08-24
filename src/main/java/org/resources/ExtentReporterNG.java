package org.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.pageobjectmodel.BaseUtils;

import java.io.IOException;
import java.util.Properties;

public class ExtentReporterNG {

    public static ExtentReports getReportObject() throws IOException {
/*        Properties prop = BaseUtils.loadPropertyFile();
        String path = prop.getProperty("report.path");*/

        String path = System.getProperty("user.dir") +"//reports//index.html";

        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        reporter.config().setReportName("Selenium 4.0 Test Automation Result");
        reporter.config().setDocumentTitle("Test Summary");

        ExtentReports extentReports = new ExtentReports();
        extentReports.attachReporter(reporter);
        extentReports.setSystemInfo("Tester", "Debanjan");
        return extentReports;
    }
}
