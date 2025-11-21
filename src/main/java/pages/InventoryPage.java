package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private WebDriver driver;
    private By pageTitle = By.className("app_logo");
    private By cartIcon = By.className("shopping_cart_link");
    private By products = By.className("inventory_item");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public boolean isCartIconDisplayed() {
        return driver.findElement(cartIcon).isDisplayed();
    }

    public int getProductCount() {
        return driver.findElements(products).size();
    }

    public void addProductToCart(String productName) {
        driver.findElement(By.xpath("//div[text()='"+productName+"']/ancestor::div[@class='inventory_item']//button")).click();
    }
    public boolean isAddToCartButtonDisplayed(String productName) {
        return driver.findElement(By.xpath("//div[text()='"+productName+"']/ancestor::div[@class='inventory_item']//button[text()='Add to cart']")).isDisplayed();
    }
    public boolean isRemoveButtonDisplayed(String productName) {
        return driver.findElement(By.xpath("//div[text()='"+productName+"']/ancestor::div[@class='inventory_item']//button[text()='Remove']")).isDisplayed();
    }
    public void openCart() {
        driver.findElement(By.className("shopping_cart_link")).click();
    }
}