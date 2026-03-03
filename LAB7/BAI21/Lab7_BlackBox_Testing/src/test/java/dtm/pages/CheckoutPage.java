package dtm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CheckoutPage {
    private WebDriver driver;
    
    @FindBy(className = "title")
    private WebElement pageTitle;
    
    @FindBy(id = "first-name")
    private WebElement firstNameField;
    
    @FindBy(id = "last-name")
    private WebElement lastNameField;
    
    @FindBy(id = "postal-code")
    private WebElement postalCodeField;
    
    @FindBy(id = "continue")
    private WebElement continueButton;
    
    @FindBy(id = "cancel")
    private WebElement cancelButton;
    
    @FindBy(id = "finish")
    private WebElement finishButton;
    
    @FindBy(className = "complete-header")
    private WebElement completeHeader;
    
    @FindBy(className = "summary_total_label")
    private WebElement totalLabel;
    
    @FindBy(className = "summary_subtotal_label")
    private WebElement itemTotalLabel;
    
    @FindBy(className = "summary_tax_label")
    private WebElement taxLabel;
    
    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;
    
    @FindBy(className = "cart_item")
    private List<WebElement> overviewItems;
    
    @FindBy(className = "summary_info_label")
    private List<WebElement> paymentShippingInfo;
    
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public boolean isCheckoutStepOneLoaded() {
        return pageTitle.getText().equals("Checkout: Your Information");
    }
    
    public boolean isCheckoutStepTwoLoaded() {
        return pageTitle.getText().equals("Checkout: Overview");
    }
    
    public boolean isCheckoutCompleteLoaded() {
        return pageTitle.getText().equals("Checkout: Complete!");
    }
    
    /** Điền thông tin checkout */
    public void dienThongTinCheckout(String firstName, String lastName, String postalCode) {
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
        postalCodeField.clear();
        postalCodeField.sendKeys(postalCode);
    }
    
    /** Lấy Item Total (không bao gồm tax) */
    public double layItemTotal() {
        String itemTotalText = itemTotalLabel.getText().replace("Item total: $", "");
        return Double.parseDouble(itemTotalText);
    }
    
    /** Lấy Tax amount */
    public double layTax() {
        String taxText = taxLabel.getText().replace("Tax: $", "");
        return Double.parseDouble(taxText);
    }
    
    /** Lấy Total amount (bao gồm tax) */
    public double layTotal() {
        String totalText = totalLabel.getText().replace("Total: $", "");
        return Double.parseDouble(totalText);
    }
    
    /** Kiểm tra tính toán giá có chính xác không */
    public boolean kiemTraTinhToanGia() {
        double itemTotal = layItemTotal();
        double tax = layTax();
        double total = layTotal();
        double expectedTotal = itemTotal + tax;
        return Math.abs(total - expectedTotal) < 0.01; // Cho phép sai số 1 cent
    }
    
    /** Kiểm tra tax có đúng 8% không */
    public boolean kiemTraTax8Percent() {
        double itemTotal = layItemTotal();
        double tax = layTax();
        double expectedTax = itemTotal * 0.08;
        return Math.abs(tax - expectedTax) < 0.01; // Cho phép sai số 1 cent
    }
    
    /** Lấy số lượng sản phẩm trong overview */
    public int laySoLuongSanPhamOverview() {
        return overviewItems.size();
    }
    
    /** Kiểm tra thông tin Payment & Shipping */
    public boolean kiemTraPaymentShippingInfo() {
        for (WebElement info : paymentShippingInfo) {
            String text = info.getText();
            if (text.contains("SauceCard") || text.contains("Free Pony Express")) {
                return true;
            }
        }
        return false;
    }
    
    public void clickContinue() {
        continueButton.click();
    }
    
    public void clickFinish() {
        finishButton.click();
    }
    
    public void clickCancel() {
        cancelButton.click();
    }
    
    public String getCompleteMessage() {
        return completeHeader.getText();
    }
    
    public String getTotalAmount() {
        return totalLabel.getText();
    }
    
    public String getErrorMessage() {
        return errorMessage.getText();
    }
    
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    // Giữ lại method cũ để tương thích
    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        dienThongTinCheckout(firstName, lastName, postalCode);
    }
}