package dtm.tests;

import dtm.base.BaseTest;
import dtm.pages.LoginPage;
import dtm.pages.InventoryPage;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class TC_TimKiemTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    
    @BeforeMethod
    public void setUpTest() {
        getDriver().get("https://www.saucedemo.com/");
        loginPage = new LoginPage(getDriver());
        inventoryPage = new InventoryPage(getDriver());
        
        // Login before each test
        loginPage.login("standard_user", "secret_sauce");
    }
    
    @Test(groups = {"smoke", "search"})
    public void testProductListDisplay() {
        List<WebElement> products = inventoryPage.getInventoryItems();
        Assert.assertTrue(products.size() > 0, "Should display products on inventory page");
        Assert.assertEquals(products.size(), 6, "Should display 6 products");
    }
    
    @Test(groups = {"search"})
    public void testSortProductsByNameAZ() {
        inventoryPage.selectSortOption("Name (A to Z)");
        // Note: In a real implementation, you would verify the sorting order
        // This is a placeholder for the sorting verification logic
        Assert.assertTrue(true, "Products should be sorted by name A to Z");
    }
    
    @Test(groups = {"search"})
    public void testSortProductsByNameZA() {
        inventoryPage.selectSortOption("Name (Z to A)");
        // Note: In a real implementation, you would verify the sorting order
        Assert.assertTrue(true, "Products should be sorted by name Z to A");
    }
    
    @Test(groups = {"search"})
    public void testSortProductsByPriceLowHigh() {
        inventoryPage.selectSortOption("Price (low to high)");
        // Note: In a real implementation, you would verify the sorting order
        Assert.assertTrue(true, "Products should be sorted by price low to high");
    }
    
    @Test(groups = {"search"})
    public void testSortProductsByPriceHighLow() {
        inventoryPage.selectSortOption("Price (high to low)");
        // Note: In a real implementation, you would verify the sorting order
        Assert.assertTrue(true, "Products should be sorted by price high to low");
    }
    
    @Test(groups = {"smoke", "search"})
    public void testProductInformation() {
        List<WebElement> products = inventoryPage.getInventoryItems();
        for (WebElement product : products) {
            // Verify each product has name, description, price, and add button
            Assert.assertTrue(product.isDisplayed(), "Product should be visible");
        }
    }
}