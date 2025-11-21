package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import pages.LoginPage;
import pages.InventoryPage;
import pages.CartPage;
import utils.DataDriven;
import org.testng.Assert;
import org.testng.annotations.*;
import org.json.simple.JSONObject;

import java.util.Objects;
import java.util.Set;

public class CartTest extends BaseTest {
    LoginPage loginPage;
    InventoryPage inventoryPage;
    CartPage cartPage;
    JSONObject testData;

    @BeforeClass
    public void loadData() {
        testData = DataDriven.jsonReader("../../testData/testData.json");
    }

    @BeforeMethod
    public void pageInit() {
        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
    }

    // 1. SOCIAL LINKS

    @Test
    public void testSocialLinks() {
        JSONObject valid = (JSONObject) testData.get("validUser");
        loginPage.enterUsername(valid.get("username").toString());
        loginPage.enterPassword(valid.get("password").toString());
        loginPage.clickLogin();

        String mainWindow = driver.getWindowHandle();

        // LinkedIn
        driver.findElement(By.cssSelector("a[href*='linkedin']")).click();
        switchToLastTab();
        Assert.assertTrue(Objects.requireNonNull(driver.getCurrentUrl()).contains("linkedin"));
        driver.close();
        driver.switchTo().window(mainWindow);

        // Facebook
        driver.findElement(By.cssSelector("a[href*='facebook']")).click();
        switchToLastTab();
        Assert.assertTrue(driver.getCurrentUrl().contains("facebook"));
        driver.close();
        driver.switchTo().window(mainWindow);

        // X (Twitter)
        driver.findElement(By.cssSelector("a[href*='twitter']")).click();
        switchToLastTab();
        Assert.assertTrue(driver.getCurrentUrl().contains("x.com"));
        driver.close();
        driver.switchTo().window(mainWindow);
    }

    private void switchToLastTab() {
        Set<String> handles = driver.getWindowHandles();
        for (String handle : handles) {
            driver.switchTo().window(handle);
        }
    }

    // 2. CART EMPTY

    @Test
    public void testCartIsEmpty() {
        JSONObject valid = (JSONObject) testData.get("validUser");
        loginPage.enterUsername(valid.get("username").toString());
        loginPage.enterPassword(valid.get("password").toString());
        loginPage.clickLogin();

        inventoryPage.openCart();
        cartPage = new CartPage(driver);
        Assert.assertEquals(cartPage.getItemCount(), 0, "Cart is not empty");
    }

    // 3. ADD 3 PRODUCTS & VERIFY CART

    @Test
    public void testAddThreeSpecificProducts() {
        JSONObject valid = (JSONObject) testData.get("validUser");
        loginPage.enterUsername(valid.get("username").toString());
        loginPage.enterPassword(valid.get("password").toString());
        loginPage.clickLogin();

        String[] products = { "Sauce Labs Backpack", "Sauce Labs Bolt T-Shirt", "Sauce Labs Onesie" };
        for (String product : products) {
            inventoryPage.addProductToCart(product);
        }
        inventoryPage.openCart();
        cartPage = new CartPage(driver);

        for (String product : products) {
            Assert.assertTrue(cartPage.isProductPresent(product), "Product not in cart: " + product);
        }
        Assert.assertEquals(cartPage.getItemCount(), 3, "Cart does not contain 3 items");
    }

    // 4. REMOVE ONE PRODUCT & VERIFY

    @Test
    public void testRemoveOneProduct() {
        JSONObject valid = (JSONObject) testData.get("validUser");
        loginPage.enterUsername(valid.get("username").toString());
        loginPage.enterPassword(valid.get("password").toString());
        loginPage.clickLogin();

        String[] products = { "Sauce Labs Backpack", "Sauce Labs Bolt T-Shirt", "Sauce Labs Onesie" };
        for (String product : products) {
            inventoryPage.addProductToCart(product);
        }
        inventoryPage.openCart();
        cartPage = new CartPage(driver);

        cartPage.removeProduct("Sauce Labs Bolt T-Shirt");
        cartPage.clickContinueShopping();

        Assert.assertTrue(inventoryPage.isAddToCartButtonDisplayed("Sauce Labs Bolt T-Shirt"),
                "Button for Bolt T-Shirt should be 'Add to cart'");
        Assert.assertTrue(inventoryPage.isRemoveButtonDisplayed("Sauce Labs Backpack"),
                "Button for Backpack should be 'Remove'");
        Assert.assertTrue(inventoryPage.isRemoveButtonDisplayed("Sauce Labs Onesie"),
                "Button for Onesie should be 'Remove'");
    }
}