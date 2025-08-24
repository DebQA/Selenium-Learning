package com.basetest;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.pageobjectmodel.BaseUtils;
import org.pageobjectmodel.LoginPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BrowserInit {
    WebDriver driver;
    String baseUrl;

    public WebDriver initDriver() throws IOException {
        Properties prop = BaseUtils.loadPropertyFile();
        baseUrl = prop.getProperty("baseUrl");

        String browser = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");

        if(browser.equalsIgnoreCase("chrome")){
            System.out.println("Chrome Browser found...");
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("firefox")) {
            System.out.println("Firefox Browser found...");
            driver = new FirefoxDriver();
        } else {
            driver = null;
            System.out.println("No Browser Found. Hence, Driver Initialization Failed!! Test halted..");
        }

        driver.manage().window().maximize();
        return driver;
    }

    //To read Json file and convert to List<HashMap>
    public List<HashMap<String, String>> getJsonToMap(String testDataPath) throws IOException {
        String path = System.getProperty("user.dir") + testDataPath ;
        String jsonContent = FileUtils.readFileToString(new File(path));
        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
        });
        return data;
    }


    public String getScreenshot(String testcaseName, WebDriver driver) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        Properties prop = BaseUtils.loadPropertyFile();
        String path = prop.getProperty("screenshot.path");
        File file = new File(path + testcaseName + ".png");
        FileUtils.copyFile(source, file);
        return path + testcaseName + ".png";
    }
    @BeforeMethod
    public LoginPage launchApp() throws IOException {
            driver = initDriver();
            driver.get(baseUrl);
            return new LoginPage(driver);
    }

    @AfterMethod
    public void tearDown(){
        if(driver!=null){
            driver.quit();
            System.out.println("Browser Closed..");
        } else {
            System.out.println("No Active Browser found..");
        }

    }
}
