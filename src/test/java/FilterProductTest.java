import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FilterProductTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String loginUrl =
            "http://localhost/websiteBanHang/user/dangnhap1.php";

    private final String homeUrl =
            "http://localhost/websiteBanHang/user/trangchu.php";

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        loginUser();
    }

    private void loginUser() {
        driver.get(loginUrl);

        driver.findElement(By.name("username"))
                .sendKeys("HHY");

        driver.findElement(By.name("password"))
                .sendKeys("123");

        driver.findElement(By.name("dangnhap"))
                .click();

        wait.until(webDriver ->
                webDriver.getCurrentUrl().contains("trangchu.php")
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("trangchu.php"),
                "Đăng nhập khách hàng không thành công."
        );
    }

    private void moDanhMuc(int maDanhMuc) {
        driver.get(homeUrl + "?danhmuc=" + maDanhMuc);

        wait.until(webDriver ->
                webDriver.getCurrentUrl()
                        .contains("danhmuc=" + maDanhMuc)
        );
    }

    // =====================================================
    // TC_FILTER_01
    // Danh mục Áo - MaDanhMuc = 1
    // Expected: Hiển thị Áo thun nữ
    // =====================================================
    @Test
    public void TC_FILTER_01_DanhMucAo() {
        moDanhMuc(1);

        String page = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
                page.contains("áo thun nữ"),
                "Danh mục Áo không hiển thị sản phẩm Áo thun nữ."
        );

        Assert.assertFalse(
                page.contains("dép crocs"),
                "Danh mục Áo vẫn hiển thị sản phẩm Dép Crocs."
        );

        Assert.assertFalse(
                page.contains("quần jean"),
                "Danh mục Áo vẫn hiển thị sản phẩm quần jean."
        );
    }

    // =====================================================
    // TC_FILTER_02
    // Danh mục Quần - MaDanhMuc = 2
    // Expected: Hiển thị quần jean và quần jean cá tính
    // =====================================================
    @Test
    public void TC_FILTER_02_DanhMucQuan() {
        moDanhMuc(2);

        String page = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
                page.contains("quần jean"),
                "Danh mục Quần không hiển thị sản phẩm quần jean."
        );

        Assert.assertTrue(
                page.contains("quần jean cá tính"),
                "Danh mục Quần không hiển thị sản phẩm quần jean cá tính."
        );

        Assert.assertFalse(
                page.contains("áo thun nữ"),
                "Danh mục Quần vẫn hiển thị sản phẩm Áo thun nữ."
        );

        Assert.assertFalse(
                page.contains("dép crocs"),
                "Danh mục Quần vẫn hiển thị sản phẩm Dép Crocs."
        );
    }

    // =====================================================
    // TC_FILTER_03
    // Danh mục Dép - MaDanhMuc = 6
    // Expected: Hiển thị Dép Crocs
    // =====================================================
    @Test
    public void TC_FILTER_03_DanhMucDep() {
        moDanhMuc(6);

        String page = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
                page.contains("dép crocs"),
                "Danh mục Dép không hiển thị sản phẩm Dép Crocs."
        );

        Assert.assertFalse(
                page.contains("áo thun nữ"),
                "Danh mục Dép vẫn hiển thị sản phẩm Áo thun nữ."
        );

        Assert.assertFalse(
                page.contains("quần jean"),
                "Danh mục Dép vẫn hiển thị sản phẩm quần jean."
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}