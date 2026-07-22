import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartManagementTest {

    private WebDriver driver;
    private WebDriverWait wait;

    private final String loginUrl =
            "http://localhost/websiteBanHang/user/dangnhap1.php";

    private final String addToCartUrl =
            "http://localhost/websiteBanHang/user/them_giohang.php?id=23";

    private final String cartUrl =
            "http://localhost/websiteBanHang/user/giohang.php";

    // XPath của dòng sản phẩm Áo thun nữ trong bảng giỏ hàng
    private final By aoThunNuRow = By.xpath(
            "//table//tbody//tr[.//*[contains(normalize-space(.),'Áo thun nữ')]]"
    );

    // Chạy trước mỗi testcase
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

    // Hàm đăng nhập khách hàng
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

    // Hàm thêm Áo thun nữ vào giỏ hàng
    private void addAoThunNuToCart() {
        driver.get(addToCartUrl);

        wait.until(webDriver ->
                webDriver.getCurrentUrl().contains("giohang.php")
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("giohang.php"),
                "Hệ thống không chuyển đến trang giỏ hàng."
        );
    }

    // Lấy số lượng hiện tại của Áo thun nữ
    private int getAoThunNuQuantity() {
        WebElement row = driver.findElement(aoThunNuRow);

        WebElement quantityElement = row.findElement(
                By.cssSelector("span.px-3.py-1.fw-bold")
        );

        return Integer.parseInt(
                quantityElement.getText().trim()
        );
    }

    // =====================================================
    // TC_CART_01
    // Thêm Áo thun nữ vào giỏ hàng
    // =====================================================
    @Test
    public void TC_CART_01_ThemAoThunNuVaoGioHang() {
        addAoThunNuToCart();

        wait.until(webDriver ->
                !webDriver.findElements(aoThunNuRow).isEmpty()
        );

        String page = driver.getPageSource().toLowerCase();

        Assert.assertTrue(
                page.contains("áo thun nữ"),
                "Giỏ hàng không hiển thị sản phẩm Áo thun nữ."
        );

        Assert.assertTrue(
                page.contains("tổng tiền"),
                "Giỏ hàng không hiển thị tổng tiền."
        );

        Assert.assertTrue(
                page.contains("thanh toán đơn hàng"),
                "Giỏ hàng không hiển thị nút Thanh toán đơn hàng."
        );
    }

    // =====================================================
    // TC_CART_02
    // Tăng số lượng Áo thun nữ
    // =====================================================
    @Test
    public void TC_CART_02_TangSoLuongAoThunNu() {
        addAoThunNuToCart();

        wait.until(webDriver ->
                !webDriver.findElements(aoThunNuRow).isEmpty()
        );

        int quantityBefore = getAoThunNuQuantity();

        WebElement productRow = driver.findElement(aoThunNuRow);

        WebElement increaseButton = productRow.findElement(
                By.xpath(".//a[contains(@href,'action=tang')]")
        );

        increaseButton.click();

        wait.until(webDriver ->
                getAoThunNuQuantity() == quantityBefore + 1
        );

        int quantityAfter = getAoThunNuQuantity();

        Assert.assertEquals(
                quantityAfter,
                quantityBefore + 1,
                "Số lượng sản phẩm không tăng thêm 1."
        );

        Assert.assertTrue(
                driver.getPageSource()
                        .toLowerCase()
                        .contains("tổng tiền"),
                "Tổng tiền không được hiển thị sau khi tăng số lượng."
        );
    }

    // =====================================================
    // TC_CART_03
    // Chuyển từ giỏ hàng sang trang thanh toán
    // =====================================================
    @Test
    public void TC_CART_03_MoTrangThanhToan() {
        addAoThunNuToCart();

        wait.until(webDriver ->
                !webDriver.findElements(
                        By.partialLinkText("Thanh toán đơn hàng")
                ).isEmpty()
        );

        driver.findElement(
                By.partialLinkText("Thanh toán đơn hàng")
        ).click();

        wait.until(webDriver ->
                webDriver.getCurrentUrl().contains("thanhtoan.php")
        );

        String page = driver.getPageSource();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("thanhtoan.php"),
                "Hệ thống không chuyển đến trang thanh toán."
        );

        Assert.assertTrue(
                page.contains("THÔNG TIN GIAO HÀNG"),
                "Trang thanh toán không hiển thị thông tin giao hàng."
        );

        Assert.assertTrue(
                page.contains("ĐƠN HÀNG"),
                "Trang thanh toán không hiển thị thông tin đơn hàng."
        );
    }

    // Đóng trình duyệt sau mỗi testcase
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}