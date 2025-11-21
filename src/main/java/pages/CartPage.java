package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    WebDriver driver;

    // Locators
    private By cartItems = By.className("cart_item");
    private By removeButton = By.xpath("//button[text()='Remove']");
    private By continueShoppingBtn = By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getItemCount() {
        return driver.findElements(cartItems).size();
    }

    public boolean isProductPresent(String productName) {
        return !driver.findElements(By.xpath("//div[@class='cart_item']//div[text()='" + productName + "']")).isEmpty();
    }

    public void removeProduct(String productName) {
        driver.findElement(By.xpath("//div[text()='"+productName+"']/ancestor::div[@class='cart_item']//button[text()='Remove']")).click();
    }

    public void clickContinueShopping() {
        driver.findElement(continueShoppingBtn).click();
    }
}