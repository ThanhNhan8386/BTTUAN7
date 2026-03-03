package dtm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.List;

public class CartPage {
    private WebDriver driver;
    
    @FindBy(className = "title")
    private WebElement pageTitle;
    
    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;
    
    @FindBy(id = "checkout")
    private WebElement checkoutButton;
    
    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;
    
    @FindBy(className = "cart_quantity")
    private List<WebElement> itemQuantities;
    
    @FindBy(className = "inventory_item_name")
    private List<WebElement> itemNames;
    
    @FindBy(className = "inventory_item_price")
    private List<WebElement> itemPrices;
    
    @FindBy(xpath = "//button[contains(text(),'Remove')]")
    private List<WebElement> removeButtons;
    
    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public boolean isPageLoaded() {
        return pageTitle.getText().equals("Your Cart");
    }
    
    /** Trả về số lượng sản phẩm trong giỏ */
    public int laySoLuongSanPham() {
        return cartItems.size();
    }
    
    /** Xóa sản phẩm theo tên */
    public void xoaSanPhamTheoTen(String tenSanPham) {
        for (WebElement item : cartItems) {
            WebElement nameElement = item.findElement(By.className("inventory_item_name"));
            if (nameElement.getText().equals(tenSanPham)) {
                WebElement removeButton = item.findElement(By.tagName("button"));
                removeButton.click();
                break;
            }
        }
    }
    
    /** Xóa tất cả sản phẩm trong giỏ */
    public void xoaTatCaSanPham() {
        // Tạo copy của list để tránh ConcurrentModificationException
        List<WebElement> itemsToRemove = new ArrayList<>(cartItems);
        for (WebElement item : itemsToRemove) {
            WebElement removeButton = item.findElement(By.tagName("button"));
            removeButton.click();
        }
    }
    
    /** Kiểm tra giỏ hàng có trống không */
    public boolean laGioHangTrong() {
        return cartItems.isEmpty();
    }
    
    /** Kiểm tra nút Checkout có enabled không */
    public boolean laNutCheckoutEnabled() {
        return checkoutButton.isEnabled();
    }
    
    /** Click nút Checkout */
    public void clickCheckout() {
        checkoutButton.click();
    }
    
    /** Click Continue Shopping */
    public void clickContinueShopping() {
        continueShoppingButton.click();
    }
    
    /** Lấy danh sách tên sản phẩm trong giỏ */
    public List<String> layDanhSachTenSanPham() {
        List<String> names = new ArrayList<>();
        for (WebElement nameElement : itemNames) {
            names.add(nameElement.getText());
        }
        return names;
    }
    
    /** Lấy danh sách giá sản phẩm trong giỏ */
    public List<Double> layDanhSachGiaSanPham() {
        List<Double> prices = new ArrayList<>();
        for (WebElement priceElement : itemPrices) {
            String priceText = priceElement.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }
    
    // Giữ lại các method cũ để tương thích
    public int getCartItemCount() {
        return laySoLuongSanPham();
    }
    
    public void removeItem(String productName) {
        xoaSanPhamTheoTen(productName);
    }
    
    public boolean isProductInCart(String productName) {
        return layDanhSachTenSanPham().contains(productName);
    }
    
    public List<WebElement> getCartItems() {
        return cartItems;
    }
}