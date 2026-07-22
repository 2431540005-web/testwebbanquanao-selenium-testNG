import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UserManagementTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String loginUrl =
            "http://localhost/websiteBanHang/admin/dangnhap.php";

    private final String customerUrl =
            "http://localhost/websiteBanHang/admin/khachhang.php";

    // =====================================================
    // Chạy trước mỗi testcase:
    // - Mở Chrome
    // - Đăng nhập Admin
    // =====================================================
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        loginAdmin();
    }

    // =====================================================
    // Hàm đăng nhập Admin dùng chung
    // =====================================================
    private void loginAdmin() {
        driver.get(loginUrl);

        driver.findElement(By.name("username"))
                .sendKeys("admin");

        driver.findElement(By.name("password"))
                .sendKeys("123");

        driver.findElement(By.name("dangnhap"))
                .click();

        wait.until(webDriver ->
                webDriver.getCurrentUrl()
                        .contains("trangchu.php")
        );

        Assert.assertTrue(
                driver.getCurrentUrl()
                        .contains("trangchu.php"),
                "Đăng nhập Admin không thành công."
        );
    }

    // =====================================================
    // Hàm lấy danh sách dòng khách hàng
    // =====================================================
    private List<WebElement> getCustomerRows() {
        List<WebElement> rows = driver.findElements(
                By.cssSelector("table tbody tr")
        );

        Assert.assertFalse(
                rows.isEmpty(),
                "Danh sách không có khách hàng để kiểm thử."
        );

        return rows;
    }

    // =====================================================
    // TC_USER_01
    // Kiểm tra hiển thị danh sách khách hàng
    // =====================================================
    @Test
    public void TC_USER_01_HienThiDanhSachKhachHang() {
        driver.get(customerUrl);

        String pageSource = driver.getPageSource();

        Assert.assertTrue(
                pageSource.contains("QUẢN LÝ KHÁCH HÀNG"),
                "Không hiển thị tiêu đề Quản lý khách hàng."
        );

        Assert.assertTrue(
                pageSource.contains("Mã KH")
                && pageSource.contains("Họ tên")
                && pageSource.contains("Email")
                && pageSource.contains("Số điện thoại")
                && pageSource.contains("Địa chỉ")
                && pageSource.contains("Thao tác"),
                "Bảng khách hàng chưa hiển thị đầy đủ các cột."
        );

        getCustomerRows();
    }

    // =====================================================
    // TC_USER_02
    // Kiểm tra xem chi tiết khách hàng đầu tiên
    // =====================================================
    @Test
    public void TC_USER_02_XemChiTietKhachHang() {
        driver.get(customerUrl);

        List<WebElement> rows = getCustomerRows();
        WebElement firstRow = rows.get(0);

        firstRow.findElement(
                By.linkText("Xem")
        ).click();

        wait.until(webDriver ->
                webDriver.getCurrentUrl()
                        .contains("chitiet_khachhang.php")
        );

        String pageSource = driver.getPageSource();

        Assert.assertTrue(
                pageSource.contains("CHI TIẾT KHÁCH HÀNG"),
                "Không hiển thị trang Chi tiết khách hàng."
        );

        Assert.assertTrue(
                pageSource.contains("Mã khách hàng")
                && pageSource.contains("Họ và tên")
                && pageSource.contains("Email")
                && pageSource.contains("Số điện thoại")
                && pageSource.contains("Địa chỉ"),
                "Thông tin chi tiết khách hàng chưa đầy đủ."
        );
    }


    @Test
    public void TC_USER_03_XoaKhachHang() {
        driver.get(customerUrl);

        List<WebElement> rowsBefore = getCustomerRows();
        int numberOfCustomersBefore = rowsBefore.size();

        WebElement firstRow = rowsBefore.get(0);

        String customerIdBefore =
                firstRow.findElement(By.cssSelector("td"))
                        .getText();

        firstRow.findElement(
                By.linkText("Xóa")
        ).click();

        // Hộp thoại xác nhận JavaScript trong thuộc tính onclick
        Alert alert = driver.switchTo().alert();

        Assert.assertTrue(
                alert.getText()
                        .contains("Bạn có chắc chắn muốn xóa khách hàng này"),
                "Không hiển thị đúng hộp thoại xác nhận xóa."
        );

        alert.accept();

        wait.until(webDriver ->
                webDriver.getCurrentUrl()
                        .contains("khachhang.php")
        );

        List<WebElement> rowsAfter = driver.findElements(
                By.cssSelector("table tbody tr")
        );

        Assert.assertEquals(
                rowsAfter.size(),
                numberOfCustomersBefore - 1,
                "Số lượng khách hàng không giảm sau khi xóa."
        );

        Assert.assertFalse(
                driver.getPageSource()
                        .contains(customerIdBefore),
                "Khách hàng đã xóa vẫn còn xuất hiện trong danh sách."
        );
    }

    // =====================================================
    // Chạy sau mỗi testcase
    // =====================================================
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}