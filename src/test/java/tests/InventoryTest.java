package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import utils.DataDriven;
import org.testng.Assert;
import org.testng.annotations.*;
import org.json.simple.JSONObject;

public class InventoryTest extends BaseTest {
    LoginPage loginPage;
    InventoryPage inventoryPage;
    JSONObject testData;

    @BeforeClass
    public void loadData() {
        testData = DataDriven.jsonReader("../../testData/testData.json");
    }

    @Test
    public void testInventoryElements() {
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);

        JSONObject valid = (JSONObject) testData.get("validUser");
        loginPage.enterUsername(valid.get("username").toString());
        loginPage.enterPassword(valid.get("password").toString());
        loginPage.clickLogin();

        Assert.assertTrue(driver.getCurrentUrl().contains("/inventory.html"));
        Assert.assertEquals(inventoryPage.getTitle(), "Swag Labs");
        Assert.assertTrue(inventoryPage.isCartIconDisplayed());
        Assert.assertEquals(inventoryPage.getProductCount(), 6);
    }
}