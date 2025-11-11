package tests;

import base.BaseTest;
import pages.LoginPage;
import utils.DataDriven;
import org.testng.Assert;
import org.testng.annotations.*;
import org.json.simple.JSONObject;

public class LoginTest extends BaseTest {
    LoginPage loginPage;
    JSONObject testData;

    @BeforeClass
    public void loadData() {
        testData = DataDriven.jsonReader("../../testData/testData.json");
    }

    @BeforeMethod
    public void pageInit() {
        loginPage = new LoginPage(driver);
    }

    @Test
    public void testSuccessfulLogin() {
        JSONObject valid = (JSONObject) testData.get("validUser");
        loginPage.enterUsername(valid.get("username").toString());
        loginPage.enterPassword(valid.get("password").toString());
        loginPage.clickLogin();
        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory.html"));
    }

    @Test
    public void testInvalidLogin() {
        JSONObject invalid = (JSONObject) testData.get("invalidUser");
        loginPage.enterUsername(invalid.get("username").toString());
        loginPage.enterPassword(invalid.get("password").toString());
        loginPage.clickLogin();
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Username and password do not match"));
    }

    @Test
    public void testLoginWithoutPassword() {
        JSONObject valid = (JSONObject) testData.get("validUser");
        loginPage.enterUsername(valid.get("username").toString());
        loginPage.enterPassword(""); // Leave password blank
        loginPage.clickLogin();
        String error = loginPage.getErrorMessage();
        Assert.assertTrue(error.contains("Password is required"));
    }
}