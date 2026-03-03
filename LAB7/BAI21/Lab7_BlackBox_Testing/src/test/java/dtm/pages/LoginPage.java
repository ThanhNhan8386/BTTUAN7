package dtm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    private WebDriver driver;
    
    // TODO: Khai báo WebElement bằng @FindBy
    // Gợi ý: userNameField, passwordField, loginButton, errorMessage
    @FindBy(id = "user-name")
    private WebElement userNameField;
    
    @FindBy(id = "password")
    private WebElement passwordField;
    
    @FindBy(id = "login-button")
    private WebElement loginButton;
    
    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;
    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void nhapUsername(String username) { 
        /* TODO */
        if (username != null) {
            userNameField.clear();
            userNameField.sendKeys(username);
        }
    }
    
    public void nhapPassword(String password) { 
        /* TODO */
        if (password != null) {
            passwordField.clear();
            passwordField.sendKeys(password);
        }
    }
    
    public void clickDangNhap() { 
        /* TODO */
        loginButton.click();
    }
    
    /** Thực hiện đăng nhập đầy đủ */
    public void dangNhap(String user, String pass) { 
        /* TODO */
        nhapUsername(user);
        nhapPassword(pass);
        clickDangNhap();
    }
    
    /** Trả về nội dung thông báo lỗi, null nếu không có lỗi */
    public String layThongBaoLoi() { 
        /* TODO */ 
        try {
            if (errorMessage.isDisplayed()) {
                return errorMessage.getText();
            }
        } catch (Exception e) {
            // Không có thông báo lỗi
        }
        return null; 
    }
    
    /** Kiểm tra đã chuyển sang trang inventory chưa */
    public boolean isDangOTrangSanPham() { 
        /* TODO */
        try {
            // Kiểm tra URL có chứa "/inventory.html" không
            return driver.getCurrentUrl().contains("/inventory.html");
        } catch (Exception e) {
            return false;
        }
    }
    
    // Giữ lại các method cũ để tương thích với test hiện tại
    public void enterUsername(String username) {
        nhapUsername(username);
    }
    
    public void enterPassword(String password) {
        nhapPassword(password);
    }
    
    public void clickLoginButton() {
        clickDangNhap();
    }
    
    public void login(String username, String password) {
        dangNhap(username, password);
    }
    
    public String getErrorMessage() {
        return layThongBaoLoi();
    }
    
    public boolean isErrorMessageDisplayed() {
        return layThongBaoLoi() != null;
    }
}