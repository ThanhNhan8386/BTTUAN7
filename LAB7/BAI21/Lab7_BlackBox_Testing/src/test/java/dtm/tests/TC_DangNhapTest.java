package dtm.tests;

import dtm.base.BaseTest;
import dtm.data.DangNhapData;
import dtm.pages.LoginPage;
import dtm.pages.InventoryPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC_DangNhapTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    
    @BeforeMethod
    public void setUpTest() {
        getDriver().get("https://www.saucedemo.com/");
        loginPage = new LoginPage(getDriver());
        inventoryPage = new InventoryPage(getDriver());
    }
    
    @Test(dataProvider = "du_lieu_dang_nhap",
          dataProviderClass = DangNhapData.class,
          description = "Kiểm thử đăng nhập với nhiều bộ dữ liệu")
    public void kiemThuDangNhap(String username, String password,
                               String ketQuaMongDoi, String moTa) {
        // TODO: Khởi tạo LoginPage
        // LoginPage đã được khởi tạo trong @BeforeMethod
        
        // TODO: Thực hiện đăng nhập
        loginPage.dangNhap(username, password);
        
        // TODO: Kiểm tra kết quả dựa vào ketQuaMongDoi
        // TODO: Assert rõ ràng với message chứa moTa
        // Gợi ý: dùng switch/if để xử lý các loại kết quả mong đợi khác nhau
        
        switch (ketQuaMongDoi) {
            case "THANH_CONG":
                // Kiểm tra đã chuyển sang trang sản phẩm
                Assert.assertTrue(loginPage.isDangOTrangSanPham(), 
                    "Đăng nhập thành công - " + moTa + " - Phải chuyển sang trang sản phẩm");
                Assert.assertTrue(inventoryPage.isPageLoaded(), 
                    "Đăng nhập thành công - " + moTa + " - Trang sản phẩm phải load");
                Assert.assertNull(loginPage.layThongBaoLoi(), 
                    "Đăng nhập thành công - " + moTa + " - Không được có thông báo lỗi");
                break;
                
            case "SAI_THONG_TIN":
                // Kiểm tra vẫn ở trang login và có thông báo lỗi
                Assert.assertFalse(loginPage.isDangOTrangSanPham(), 
                    "Sai thông tin - " + moTa + " - Không được chuyển trang");
                String thongBaoLoi = loginPage.layThongBaoLoi();
                Assert.assertNotNull(thongBaoLoi, 
                    "Sai thông tin - " + moTa + " - Phải có thông báo lỗi");
                Assert.assertTrue(thongBaoLoi.contains("Epic sadface"), 
                    "Sai thông tin - " + moTa + " - Thông báo lỗi phải chứa 'Epic sadface'");
                break;
                
            case "BI_KHOA":
                // Kiểm tra thông báo tài khoản bị khóa
                Assert.assertFalse(loginPage.isDangOTrangSanPham(), 
                    "Tài khoản bị khóa - " + moTa + " - Không được chuyển trang");
                String thongBaoKhoa = loginPage.layThongBaoLoi();
                Assert.assertNotNull(thongBaoKhoa, 
                    "Tài khoản bị khóa - " + moTa + " - Phải có thông báo lỗi");
                Assert.assertTrue(thongBaoKhoa.contains("locked out"), 
                    "Tài khoản bị khóa - " + moTa + " - Thông báo phải chứa 'locked out'");
                break;
                
            case "TRUONG_TRONG":
                // Kiểm tra thông báo trường bắt buộc
                Assert.assertFalse(loginPage.isDangOTrangSanPham(), 
                    "Trường trống - " + moTa + " - Không được chuyển trang");
                String thongBaoTrong = loginPage.layThongBaoLoi();
                Assert.assertNotNull(thongBaoTrong, 
                    "Trường trống - " + moTa + " - Phải có thông báo lỗi");
                Assert.assertTrue(thongBaoTrong.contains("required"), 
                    "Trường trống - " + moTa + " - Thông báo phải chứa 'required'");
                break;
                
            case "NULL_VALUE":
                // Xử lý riêng cho giá trị null - có thể throw exception hoặc xử lý đặc biệt
                Assert.assertFalse(loginPage.isDangOTrangSanPham(), 
                    "Giá trị null - " + moTa + " - Không được chuyển trang");
                // Có thể có hoặc không có thông báo lỗi tùy thuộc vào implementation
                break;
                
            default:
                Assert.fail("Kết quả mong đợi không hợp lệ: " + ketQuaMongDoi + " - " + moTa);
        }
    }
    
    @Test(dataProvider = "du_lieu_null",
          dataProviderClass = DangNhapData.class,
          description = "Kiểm thử đăng nhập với giá trị null")
    public void kiemThuDangNhapNull(String username, String password,
                                   String ketQuaMongDoi, String moTa) {
        // Xử lý riêng cho test cases có giá trị null
        try {
            loginPage.dangNhap(username, password);
            
            // Kiểm tra không được chuyển trang
            Assert.assertFalse(loginPage.isDangOTrangSanPham(), 
                "Giá trị null - " + moTa + " - Không được chuyển trang");
                
        } catch (Exception e) {
            // Nếu có exception khi xử lý null, đó cũng là kết quả mong đợi
            Assert.assertTrue(true, "Giá trị null - " + moTa + " - Exception được xử lý: " + e.getMessage());
        }
    }
    
    // Giữ lại các test methods cũ để tương thích
    @Test(dataProvider = "validLoginData", dataProviderClass = DangNhapData.class, groups = {"smoke", "login"})
    public void testValidLogin(String username, String password) {
        loginPage.login(username, password);
        Assert.assertTrue(inventoryPage.isPageLoaded(), "Should navigate to inventory page after valid login");
    }
    
    @Test(dataProvider = "invalidLoginData", dataProviderClass = DangNhapData.class, groups = {"login"})
    public void testInvalidLogin(String username, String password, String expectedError) {
        loginPage.login(username, password);
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed");
        Assert.assertEquals(loginPage.getErrorMessage(), expectedError, "Error message should match expected");
    }
    
    @Test(groups = {"smoke", "login"})
    public void testEmptyCredentials() {
        loginPage.clickLoginButton();
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for empty credentials");
    }
}