import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrderManagementTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String loginUrl =
            "http://localhost/websiteBanHang/admin/dangnhap.php";

    private final String orderUrl =
            "http://localhost/websiteBanHang/admin/donhang.php";

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(60)
        );

        loginAdmin();
    }

 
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
                "Không đăng nhập được tài khoản Admin."
        );
    }

   
    private List<WebElement> layDanhSachDonHang() {
        List<WebElement> rows = driver.findElements(
                By.cssSelector("table tbody tr")
        );

        Assert.assertFalse(
                rows.isEmpty(),
                "Danh sách chưa có đơn hàng để kiểm thử."
        );

        return rows;
    }

   
    @Test
    public void TC_ORDER_ADMIN_01_HienThiDanhSachDonHang() {
        driver.get(orderUrl);

        String pageSource = driver.getPageSource();

        Assert.assertTrue(
                pageSource.contains("QUẢN LÝ ĐƠN HÀNG"),
                "Không hiển thị tiêu đề Quản lý đơn hàng."
        );

        Assert.assertTrue(
                pageSource.contains("Mã đơn")
                && pageSource.contains("Khách hàng")
                && pageSource.contains("Ngày đặt")
                && pageSource.contains("Trạng thái"),
                "Bảng đơn hàng chưa hiển thị đầy đủ các cột."
        );

        layDanhSachDonHang();
    }

  
    @Test
    public void TC_ORDER_ADMIN_02_CapNhatTrangThaiDangGiao() {
        driver.get(orderUrl);

        List<WebElement> rows = layDanhSachDonHang();
        WebElement firstRow = rows.get(0);

        Select statusSelect = new Select(
                firstRow.findElement(
                        By.name("TrangThaiMoi")
                )
        );

        statusSelect.selectByVisibleText("Đang giao");

        firstRow.findElement(
                By.name("capnhat_tt")
        ).click();

        wait.until(webDriver -> {
            try {
                webDriver.switchTo().alert();
                return true;
            } catch (Exception e) {
                return false;
            }
        });

        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();

        Assert.assertTrue(
                alertText.contains("Cập nhật thành công"),
                "Hệ thống không hiển thị thông báo cập nhật thành công."
        );

        alert.accept();

        wait.until(webDriver ->
                webDriver.getCurrentUrl()
                        .contains("donhang.php")
        );
    }


    @Test
    public void TC_ORDER_ADMIN_03_CapNhatTrangThaiHoanThanh() {
        driver.get(orderUrl);

        List<WebElement> rows = layDanhSachDonHang();
        WebElement firstRow = rows.get(0);

        Select statusSelect = new Select(
                firstRow.findElement(
                        By.name("TrangThaiMoi")
                )
        );

        statusSelect.selectByVisibleText("Hoàn thành");

        firstRow.findElement(
                By.name("capnhat_tt")
        ).click();

        wait.until(webDriver -> {
            try {
                webDriver.switchTo().alert();
                return true;
            } catch (Exception e) {
                return false;
            }
        });

        Alert alert = driver.switchTo().alert();
        String alertText = alert.getText();

        Assert.assertTrue(
                alertText.contains("Cập nhật thành công"),
                "Hệ thống không thông báo cập nhật thành công."
        );

        Assert.assertTrue(
                alertText.contains("doanh thu"),
                "Thông báo không cho biết thống kê doanh thu đã được cập nhật."
        );

        alert.accept();

        wait.until(webDriver ->
                webDriver.getCurrentUrl()
                        .contains("donhang.php")
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}