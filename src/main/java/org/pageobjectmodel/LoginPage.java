package org.pageobjectmodel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BaseUtils {
    WebDriver driver;
    public LoginPage(WebDriver driver){
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    //Locators
    @FindBy(how = How.ID, using= "username")
    WebElement unameInputText;
    @FindBy(how = How.ID, using = "password")
    WebElement pwdInputText;
    @FindBy(how = How.CSS, using = "[checked=checked]")
    WebElement adminUserTypeRadioBtnIsChecked;
    @FindBy(how = How.ID, using = "terms")
    WebElement termsCheckBox;
    @FindBy(how = How.ID, using = "signInBtn")
    WebElement signInBtn;
    @FindBy(how = How.CSS, using = "[style*='block']")
    WebElement errorMsgAlertPopup;
    @FindBy(how = How.CSS, using = "[value='Signing ..']")
    WebElement signingText;
    public DashboardPage loginPassTest(String email, String pwd){

        unameInputText.sendKeys(email);
        pwdInputText.sendKeys(pwd);
        if(adminUserTypeRadioBtnIsChecked.isSelected()){
            System.out.println("Admin user is already selected.Hence, Ticking the Terms!!");
            termsCheckBox.click();
        }
        else{
            System.out.println("Admin user is not selected. Will select now and then tick terms!!");
            adminUserTypeRadioBtnIsChecked.click();
            termsCheckBox.click();
        }
        signInBtn.click();
        waitForElementToAppear(signingText);
        return new DashboardPage(driver);
    }

    public void loginFailTest(String email, String pwd) {

        unameInputText.sendKeys(email);
        pwdInputText.sendKeys(pwd);
        if (adminUserTypeRadioBtnIsChecked.isSelected()) {
            System.out.println("Admin user is already selected.Hence, Ticking the Terms!!");
            termsCheckBox.click();
        } else {
            System.out.println("Admin user is not selected. Will select now and then tick terms!!");
            adminUserTypeRadioBtnIsChecked.click();
            termsCheckBox.click();
        }
        signInBtn.click();
        waitForElementToAppear(signingText);
    }

    public boolean isErrorMessageDisplayed(){
        waitForElementToAppear(errorMsgAlertPopup);
        return errorMsgAlertPopup.isDisplayed();
    }

}
