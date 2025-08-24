package org.pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage extends BaseUtils {
    WebDriver driver;
    public DashboardPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(how = How.XPATH, using = "//h1[text()='Shop Name']")
    WebElement heading;

    public boolean isHeadingDisplayed(){
        waitForElementToAppear(heading);
        System.out.println("Dashboard Page is displayed..");
        return heading.isDisplayed();
    }
}
