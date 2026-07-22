import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest {

    String loginUrl = "http://localhost/websiteBanHang/user/dangnhap1.php";

    public void login(WebDriver driver) {
        driver.get(loginUrl);
        driver.findElement(By.name("username")).sendKeys("HHY");
        driver.findElement(By.name("password")).sendKeys("123");
        driver.findElement(By.name("dangnhap")).click();
    }

    @Test
    public void TC_CART_01_ThemSanPhamVaoGio() {
        WebDriver driver = new ChromeDriver();

        login(driver);

        driver.findElement(By.partialLinkText("Thêm giỏ")).click();

        Assert.assertTrue(driver.getPageSource().contains("Giỏ")
                || driver.getPageSource().contains("giỏ")
                || driver.getPageSource().contains("sản phẩm"));

        driver.quit();
    }

    @Test
    public void TC_CART_02_MoTrangGioHangBangURL() {
        WebDriver driver = new ChromeDriver();

        login(driver);

        driver.get("http://localhost/websiteBanHang/user/giohang.php");

        Assert.assertTrue(driver.getCurrentUrl().contains("giohang.php")
                || driver.getPageSource().contains("Giỏ hàng")
                || driver.getPageSource().contains("Thanh toán"));

        driver.quit();
    }

    @Test
    public void TC_CART_03_KiemTraThongTinGioHang() {
        WebDriver driver = new ChromeDriver();

        login(driver);

        driver.get("http://localhost/websiteBanHang/user/giohang.php");

        Assert.assertTrue(driver.getPageSource().contains("Giỏ")
                || driver.getPageSource().contains("Sản phẩm")
                || driver.getPageSource().contains("Tổng")
                || driver.getPageSource().contains("Thanh toán"));

        driver.quit();
    }
}