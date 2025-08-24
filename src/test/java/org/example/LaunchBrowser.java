package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class LaunchBrowser {
        WebDriver driver;
        WebDriverWait wait;
        Wait<WebDriver> fluentWait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(30))
                .pollingEvery(Duration.ofSeconds(3))
                .ignoring(NoSuchElementException.class);
        @BeforeClass
        public void testmethod(){
            System.out.println("Before executing any test method.");
        }

    @BeforeMethod
    public void testmethodTwo() {
        System.out.println("Before executing each test method.");
    }

    @AfterMethod
    public void testmethodThree() {
        System.out.println("After executing each test method.");
    }
    @AfterClass
    public void testmethodOne() {
        System.out.println("After executing all test method.");
    }
    @Test(groups = {"smoke"})
        public void init(){
            System.out.println("Before Test Called...");
            driver = new ChromeDriver();
            //explicit wait
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            //implicit wait
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        }
        @Parameters({"URL"})
        @Test(priority = 1, groups={"smoke"}, dependsOnMethods = {"init"})
        public void openBrowser(String url) {
            System.out.println("URL:" + url);
           // driver.get("https://rahulshettyacademy.com/loginpagePractise/");
            driver.get(url);
            wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"))));
            driver.manage().window().maximize();
            System.out.println("Browser Opened and Navigated to URL..");
        }

        @Test(priority = 2)
        public void selectStaticDropdown() {
            WebElement ele = driver.findElement(By.xpath("//select[@id='ctl00_mainContent_DropDownListCurrency']"));
            Select dropdown = new Select(ele);
            dropdown.selectByIndex(3);
            String actualText = dropdown.getFirstSelectedOption().getText();
            System.out.println("Selected the Currency: "+ actualText);
            Assert.assertEquals(actualText,"USD", "Value not found!!");
        }

         @Test(priority = 3, groups={"smoke"})
            public void selectPaxDropdown() {
            driver.findElement(By.id("divpaxinfo")).click();
            wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("hrefIncAdt"))));
            for(int i=0; i<=2; i++) {
                driver.findElement(By.id("hrefIncAdt")).click();
            }
            wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("btnclosepaxoption"))));
            driver.findElement(By.id("btnclosepaxoption")).click();
            String count = driver.findElement(By.id("divpaxinfo")).getText();
            System.out.println("Total Pax Count: " + count);
            Assert.assertEquals(count, "4 Adult");

    }
       @AfterTest(groups = {"smoke"})
       public void closeBrowser(){
           System.out.println("After Test Called...");
            driver.quit();
           System.out.println("Browser & Driver Closed...");
       }
}
