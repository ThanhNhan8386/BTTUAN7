package dtm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class InventoryPage {
    private WebDriver driver;
    
    @FindBy(className = "title")
    private WebElement pageTitle;
    
    @FindBy(className = "inventory_item")
    private List<WebElement> inventoryItems;
    
    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;
    
    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;
    
    // TODO: @FindBy cho: sortDropdown, addToCartButtons (List), removeButtons (List), cartBadge, cartLink
    @FindBy(className = "product_sort_container")
    private WebElement sortDropdown;
    
    @FindBy(xpath = "//button[contains(text(),'Add to cart')]")
    private List<WebElement> addToCartButtons;
    
    @FindBy(xpath = "//button[contains(text(),'Remove')]")
    private List<WebElement> removeButtons;
    
    @FindBy(className = "inventory_item_name")
    private List<WebElement> productNames;
    
    @FindBy(className = "inventory_item_price")
    private List<WebElement> productPrices;
    
    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public boolean isPageLoaded() {
        return pageTitle.getText().equals("Products");
    }
    
    /** Thêm sản phẩm theo tên */
    public void themSanPhamTheoTen(String tenSanPham) {
        for (WebElement item : inventoryItems) {
            WebElement nameElement = item.findElement(By.className("inventory_item_name"));
            if (nameElement.getText().equals(tenSanPham)) {
                WebElement addButton = item.findElement(By.tagName("button"));
                if (addButton.getText().contains("Add to cart")) {
                    addButton.click();
                }
                break;
            }
        }
    }
    
    /** Thêm N sản phẩm đầu tiên trong danh sách */
    public void themNSanPhamDauTien(int n) {
        int count = 0;
        for (WebElement item : inventoryItems) {
            if (count >= n) break;
            WebElement addButton = item.findElement(By.tagName("button"));
            if (addButton.getText().contains("Add to cart")) {
                addButton.click();
                count++;
            }
        }
    }
    
    /** Trả về số lượng badge giỏ hàng, 0 nếu không có badge */
    public int laySoLuongBadge() {
        try {
            return Integer.parseInt(cartBadge.getText());
        } catch (Exception e) {
            return 0;
        }
    }
    
    /** Sort sản phẩm theo tùy chọn: 'az','za','lohi','hilo' */
    public void sortSanPham(String option) {
        Select select = new Select(sortDropdown);
        switch (option.toLowerCase()) {
            case "az":
                select.selectByValue("az");
                break;
            case "za":
                select.selectByValue("za");
                break;
            case "lohi":
                select.selectByValue("lohi");
                break;
            case "hilo":
                select.selectByValue("hilo");
                break;
        }
    }
    
    /** Lấy danh sách tên sản phẩm theo thứ tự hiển thị */
    public List<String> layDanhSachTenSanPham() {
        List<String> names = new ArrayList<>();
        for (WebElement nameElement : productNames) {
            names.add(nameElement.getText());
        }
        return names;
    }
    
    /** Lấy danh sách giá sản phẩm theo thứ tự hiển thị */
    public List<Double> layDanhSachGiaSanPham() {
        List<Double> prices = new ArrayList<>();
        for (WebElement priceElement : productPrices) {
            String priceText = priceElement.getText().replace("$", "");
            prices.add(Double.parseDouble(priceText));
        }
        return prices;
    }
    
    // Giữ lại các method cũ để tương thích
    public void addProductToCart(String productName) {
        themSanPhamTheoTen(productName);
    }
    
    public void clickCart() {
        cartLink.click();
    }
    
    public int getCartItemCount() {
        return laySoLuongBadge();
    }
    
    public List<WebElement> getInventoryItems() {
        return inventoryItems;
    }
    
    public void selectSortOption(String option) {
        sortDropdown.click();
        WebElement optionElement = driver.findElement(By.xpath("//option[text()='" + option + "']"));
        optionElement.click();
    }
}