package com.stepdefinition;

import com.basetest.BrowserInit;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.pageobjectmodel.DashboardPage;
import org.pageobjectmodel.LoginPage;
import org.testng.Assert;

import java.io.IOException;
import java.util.HashMap;

public class LoginTest extends BrowserInit {
    LoginPage loginPage;
    DashboardPage dashboardPage;
    @Given("^I have launched the browser and navigate to rahul academy website$")
    public void I_have_launched_the_browser_and_navaigate_to_rahul_academy_website() throws IOException {
        loginPage = launchApp();
    }

    @When("^I entered valid (.+) and (.+) & click on submit$")
    public void I_entered_valid_credentials_and_click_on_submit(String uname, String pwd){
        dashboardPage = loginPage.loginPassTest(uname,pwd);
    }

    @Then("^I should be able to view Dashboard Page on successful login$")
    public void I_should_be_able_to_view_dashboard_page_on_successful_login(){
        Assert.assertTrue(dashboardPage.isHeadingDisplayed(), "Mismatch in Heading...");
    }
}
