package com.tests;

import com.basetest.BrowserInit;
import org.openqa.selenium.WebDriver;
import org.pageobjectmodel.BaseUtils;
import org.pageobjectmodel.DashboardPage;
import org.pageobjectmodel.LoginPage;
import org.testng.Assert;
import org.testng.annotations.*;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class LoginFormTest extends BrowserInit{

    LoginPage loginPage;
    DashboardPage dashboardPage;


    @Test(dataProvider = "getValidData")
    public void loginWithValidCredentials(HashMap<String, String> map) throws IOException {
        loginPage = launchApp();
        dashboardPage = loginPage.loginPassTest(map.get("uname"), map.get("pwd"));
        Assert.assertTrue(dashboardPage.isHeadingDisplayed(), "Mismatch in Heading...");
    }

    @Test(dataProvider = "getInvalidData")
    public void loginWithInvalidCredentials(HashMap<String, String> mapOne) throws IOException {
        loginPage = launchApp();
        loginPage.loginFailTest(mapOne.get("uname"), mapOne.get("pwd"));
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error Msg is NOT displayed..");
    }

  /*  @DataProvider
    public Object[][] getValidData(){
        return new Object[][]{{"rahulshettyacademy","learning"}};
    }

    @DataProvider
    public Object[][] getInvalidData() {
        return new Object[][]{{"rahulshettyacademy", "learning001" }};
    }*/

   /* @DataProvider
    public Object[][] getValidData() {
        HashMap<String, String> map = new HashMap<>();
        map.put("uname", "rahulshettyacademy");
        map.put("pwd", "learning");
        return new Object[][]{{map}};
    }

    @DataProvider
    public Object[][] getInvalidData() {
        HashMap<String, String> mapOne = new HashMap<>();
        mapOne.put("uname", "rahulshettyacademy");
        mapOne.put("pwd", "learning001");
        return new Object[][]{{mapOne}};
    }*/

    @DataProvider
    public Object[][] getValidData() throws IOException {
        Properties prop = BaseUtils.loadPropertyFile();
        String path = prop.getProperty("test.data.path");
        List<HashMap<String,String>> data = getJsonToMap(path);
        return new Object[][]{{data.get(0)}};
    }

    @DataProvider
    public Object[][] getInvalidData() {
        HashMap<String, String> mapOne = new HashMap<>();
        mapOne.put("uname", "rahulshettyacademy");
        mapOne.put("pwd", "learning001");
        return new Object[][]{{mapOne}};
    }


}
