package org.pageobjectmodel;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseUtils {
    WebDriver driver;
    WebDriverWait wait;

    public BaseUtils(WebDriver driver){
       this.driver = driver;
    }

    public void waitForElementToAppear(WebElement element){
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public static Properties loadPropertyFile() throws IOException {
        String path = System.getProperty("user.dir") + "//src//main//java//org//resources//GlobalData.properties";
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(path);
        prop.load(fis);
        return prop;
    }


}
