package dtm.tests;

import dtm.base.BaseTest;
import dtm.pages.LoginPage;
import dtm.pages.InventoryPage;
import dtm.pages.CartPage;
import dtm.pages.CheckoutPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_CheckoutTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    
    @BeforeMethod
    public void setUpTest() {
        getDriver().get("https://www.saucedemo.com/");
        loginPage = new LoginPage(getDriver());
        inventoryPage = new InventoryPage(getDriver());
        cartPage = new CartPage(getDriver());
        checkoutPage = new CheckoutPage(getDriver());
        
        // Login and add product before each test
        loginPage.login("standard_user", "secret_sauce");
        inventoryPage.addProductToCart("Sauce Labs Backpack");
        inventoryPage.clickCart();
    }
    
    @Test(groups = {"smoke", "checkout"})
    public void testSuccessfulCheckout() {
        cartPage.clickCheckout();
        Assert.assertTrue(checkoutPage.isCheckoutStepOneLoaded(), "Should navigate to checkout step 1");
        
        checkoutPage.fillCheckoutInformation("John", "Doe", "12345");
        checkoutPage.clickContinue();
        Assert.assertTrue(checkoutPage.isCheckoutStepTwoLoaded(), "Should navigate to checkout step 2");
        
        checkoutPage.clickFinish();
        Assert.assertTrue(checkoutPage.isCheckoutCompleteLoaded(), "Should navigate to checkout complete");
        Assert.assertEquals(checkoutPage.getCompleteMessage(), "Thank you for your order!", 
            "Should display success message");
    }
    
    @Test(groups = {"checkout"})
    public void testCheckoutWithMissingFirstName() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation("", "Doe", "12345");
        checkoutPage.clickContinue();
        
        Assert.assertTrue(checkoutPage.isErrorMessageDisplayed(), "Error message should be displayed");
        Assert.assertEquals(checkoutPage.getErrorMessage(), "Error: First Name is required", 
            "Should show first name required error");
    }
    
    @Test(groups = {"checkout"})
    public void testCheckoutWithMissingLastName() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation("John", "", "12345");
        checkoutPage.clickContinue();
        
        Assert.assertTrue(checkoutPage.isErrorMessageDisplayed(), "Error message should be displayed");
        Assert.assertEquals(checkoutPage.getErrorMessage(), "Error: Last Name is required", 
            "Should show last name required error");
    }
    
    @Test(groups = {"checkout"})
    public void testCheckoutWithMissingPostalCode() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation("John", "Doe", "");
        checkoutPage.clickContinue();
        
        Assert.assertTrue(checkoutPage.isErrorMessageDisplayed(), "Error message should be displayed");
        Assert.assertEquals(checkoutPage.getErrorMessage(), "Error: Postal Code is required", 
            "Should show postal code required error");
    }
    
    @Test(groups = {"checkout"})
    public void testCheckoutCancel() {
        cartPage.clickCheckout();
        checkoutPage.clickCancel();
        Assert.assertTrue(cartPage.isPageLoaded(), "Should return to cart page after cancel");
    }
    
    @Test(groups = {"smoke", "checkout"})
    public void testCheckoutOverviewInformation() {
        cartPage.clickCheckout();
        checkoutPage.fillCheckoutInformation("John", "Doe", "12345");
        checkoutPage.clickContinue();
        
        String totalAmount = checkoutPage.getTotalAmount();
        Assert.assertTrue(totalAmount.contains("Total:"), "Should display total amount");
    }
}