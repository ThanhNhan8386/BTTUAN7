package dtm.base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.lang.reflect.Method;
import java.time.Duration;

public abstract class BaseTest {
    // TODO: Khai báo ThreadLocal<WebDriver> để hỗ trợ parallel execution
    private static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    @BeforeMethod
    public void setUp(Method method) {
        // TODO: Khởi tạo ChromeDriver qua WebDriverManager
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driverThreadLocal.set(driver);
        
        // TODO: maximize window, set implicit wait 10s
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        
        // TODO: Ghi log tên test đang chạy
        System.out.println("Starting test: " + method.getName());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        WebDriver driver = getDriver();
        
        // TODO: Nếu result là FAILURE → chụp screenshot lưu vào /screenshots/
        if (result.getStatus() == ITestResult.FAILURE) {
            // TODO: Implement screenshot capture logic here
            System.out.println("Test failed: " + result.getName() + " - Screenshot should be captured");
        }
        
        // TODO: Đóng driver, remove ThreadLocal
        if (driver != null) {
            driver.quit();
            driverThreadLocal.remove();
        }
    }

    public WebDriver getDriver() {
        // TODO: Trả về driver của thread hiện tại
        return driverThreadLocal.get();
    }
}