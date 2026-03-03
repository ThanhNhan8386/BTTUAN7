package dtm.data;

import org.testng.annotations.DataProvider;

public class DangNhapData {
    
    @DataProvider(name = "du_lieu_dang_nhap")
    public Object[][] getData() {
        // Mỗi dòng: { username, password, ketQuaMongDoi, moTa }
        // ketQuaMongDoi: "THANH_CONG", "SAI_THONG_TIN", "BI_KHOA", "TRUONG_TRONG"...
        return new Object[][] {
            // === TÀI KHOẢN HỢP LỆ ===
            {"standard_user", "secret_sauce", "THANH_CONG", "Tài khoản standard user hợp lệ"},
            {"performance_glitch_user", "secret_sauce", "THANH_CONG", "Tài khoản performance glitch user hợp lệ"},
            {"problem_user", "secret_sauce", "THANH_CONG", "Tài khoản problem user hợp lệ"},
            {"error_user", "secret_sauce", "THANH_CONG", "Tài khoản error user hợp lệ"},
            {"visual_user", "secret_sauce", "THANH_CONG", "Tài khoản visual user hợp lệ"},
            
            // === TÀI KHOẢN BỊ KHÓA ===
            {"locked_out_user", "secret_sauce", "BI_KHOA", "Tài khoản bị khóa"},
            
            // === TÀI KHOẢN KHÔNG TỒN TẠI ===
            {"invalid_user", "secret_sauce", "SAI_THONG_TIN", "Username không tồn tại"},
            {"fake_user", "secret_sauce", "SAI_THONG_TIN", "Username giả mạo"},
            {"test_user", "wrong_password", "SAI_THONG_TIN", "Username tự đặt với password sai"},
            {"admin", "admin123", "SAI_THONG_TIN", "Tài khoản admin giả"},
            {"user123", "pass123", "SAI_THONG_TIN", "Tài khoản hoàn toàn tự đặt"},
            
            // === PASSWORD SAI ===
            {"standard_user", "wrong_password", "SAI_THONG_TIN", "Username đúng, password sai"},
            {"standard_user", "123456", "SAI_THONG_TIN", "Password số đơn giản"},
            {"standard_user", "password", "SAI_THONG_TIN", "Password phổ biến"},
            {"performance_glitch_user", "secret", "SAI_THONG_TIN", "Password thiếu phần cuối"},
            
            // === TRƯỜNG TRỐNG ===
            {"", "secret_sauce", "TRUONG_TRONG", "Username trống"},
            {"standard_user", "", "TRUONG_TRONG", "Password trống"},
            {"", "", "TRUONG_TRONG", "Cả username và password trống"},
            {" ", "secret_sauce", "TRUONG_TRONG", "Username chỉ có khoảng trắng"},
            {"standard_user", " ", "TRUONG_TRONG", "Password chỉ có khoảng trắng"},
            
            // === KÝ TỰ ĐẶC BIỆT ===
            {"user@domain.com", "secret_sauce", "SAI_THONG_TIN", "Username có ký tự @"},
            {"user#123", "secret_sauce", "SAI_THONG_TIN", "Username có ký tự #"},
            {"user$pecial", "secret_sauce", "SAI_THONG_TIN", "Username có ký tự $"},
            {"user!@#$%", "secret_sauce", "SAI_THONG_TIN", "Username toàn ký tự đặc biệt"},
            {"standard_user", "pass@123", "SAI_THONG_TIN", "Password có ký tự đặc biệt"},
            
            // === KHOẢNG TRẮNG ĐẦU/CUỐI ===
            {" standard_user", "secret_sauce", "SAI_THONG_TIN", "Username có khoảng trắng đầu"},
            {"standard_user ", "secret_sauce", "SAI_THONG_TIN", "Username có khoảng trắng cuối"},
            {" standard_user ", "secret_sauce", "SAI_THONG_TIN", "Username có khoảng trắng đầu và cuối"},
            {"standard_user", " secret_sauce", "SAI_THONG_TIN", "Password có khoảng trắng đầu"},
            {"standard_user", "secret_sauce ", "SAI_THONG_TIN", "Password có khoảng trắng cuối"},
            {"standard_user", " secret_sauce ", "SAI_THONG_TIN", "Password có khoảng trắng đầu và cuối"},
            
            // === KHOẢNG TRẮNG GIỮA ===
            {"standard user", "secret_sauce", "SAI_THONG_TIN", "Username có khoảng trắng giữa"},
            {"standard_user", "secret sauce", "SAI_THONG_TIN", "Password có khoảng trắng giữa"},
            
            // === CASE SENSITIVITY ===
            {"STANDARD_USER", "secret_sauce", "SAI_THONG_TIN", "Username viết hoa"},
            {"Standard_User", "secret_sauce", "SAI_THONG_TIN", "Username viết hoa đầu từ"},
            {"standard_user", "SECRET_SAUCE", "SAI_THONG_TIN", "Password viết hoa"},
            {"standard_user", "Secret_Sauce", "SAI_THONG_TIN", "Password viết hoa đầu từ"},
            
            // === DỮ LIỆU DÀI ===
            {"verylongusernamethatexceedsnormallimit", "secret_sauce", "SAI_THONG_TIN", "Username rất dài"},
            {"standard_user", "verylongpasswordthatexceedsnormallimitandcontainsmanycharacters", "SAI_THONG_TIN", "Password rất dài"},
            
            // === SỐ VÀ KÝ TỰ ===
            {"123456", "secret_sauce", "SAI_THONG_TIN", "Username toàn số"},
            {"user123", "secret_sauce", "SAI_THONG_TIN", "Username có số"},
            {"standard_user", "123456", "SAI_THONG_TIN", "Password toàn số"}
        };
    }
    
    @DataProvider(name = "du_lieu_null")
    public Object[][] getNullData() {
        // Dữ liệu null cần xử lý riêng trong test method
        return new Object[][] {
            {null, "secret_sauce", "NULL_VALUE", "Username null"},
            {"standard_user", null, "NULL_VALUE", "Password null"},
            {null, null, "NULL_VALUE", "Cả username và password null"}
        };
    }
    
    @DataProvider(name = "validLoginData")
    public Object[][] validLoginData() {
        return new Object[][] {
            {"standard_user", "secret_sauce"},
            {"performance_glitch_user", "secret_sauce"},
            {"problem_user", "secret_sauce"},
            {"error_user", "secret_sauce"},
            {"visual_user", "secret_sauce"}
        };
    }
    
    @DataProvider(name = "invalidLoginData")
    public Object[][] invalidLoginData() {
        return new Object[][] {
            {"invalid_user", "secret_sauce", "Epic sadface: Username and password do not match any user in this service"},
            {"standard_user", "wrong_password", "Epic sadface: Username and password do not match any user in this service"},
            {"", "secret_sauce", "Epic sadface: Username is required"},
            {"standard_user", "", "Epic sadface: Password is required"},
            {"locked_out_user", "secret_sauce", "Epic sadface: Sorry, this user has been locked out."}
        };
    }
}