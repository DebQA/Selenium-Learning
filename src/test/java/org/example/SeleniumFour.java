package org.example;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import static org.openqa.selenium.support.locators.RelativeLocator.*;
public class SeleniumFour {

    public static void main(String args[]){
        //declaring the driver
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        WebElement ele = driver.findElement(By.xpath("(//input[@value='RoundTrip'])[1]"));
        //Relative Locators - To Right Of
        System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(ele)).getText());
        //Relative Locators - To Left Of
        System.out.println(driver.findElement(with(By.tagName("label")).toLeftOf(ele)).getText());
        //Relative Locators - Above
        System.out.println(driver.findElement(with(By.tagName("a")).above(ele)).getText());
        //Relative Locators - Below
        System.out.println(driver.findElement(with(By.tagName("label")).below(ele)).getText());

        //handling new window or new tab in same browser.
        driver.switchTo().newWindow(WindowType.TAB);

        //get window handles
        Set<String> handles = driver.getWindowHandles();
        Iterator<String> loop = handles.iterator();
        String pWindow = loop.next(); //parent window handle
        String cWindow = loop.next(); //child window handle

        //using window handle opening the url
        driver.switchTo().window(cWindow).get("https://rahulshettyacademy.com/");
        System.out.println(driver.findElement(By.xpath("//h2/span/strong")).getText());
        String text = driver.findElement(By.xpath("//h2/span/strong")).getText();
        //driver.close();

        //getting back to parent window
        driver.switchTo().window(pWindow);
        WebElement inputbox = driver.findElement(By.id("autosuggest"));
        inputbox.sendKeys(text);

        //Taking Partial Screenshot of web element
        File file = inputbox.getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(file, new File("Screenshot/element.png"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        //Get Height and width of the element.
        int height = inputbox.getRect().getDimension().getHeight();
        int width = inputbox.getRect().getDimension().getWidth();
        System.out.println("Dimension Height x Width: " + height + " " + width);

    }
}
