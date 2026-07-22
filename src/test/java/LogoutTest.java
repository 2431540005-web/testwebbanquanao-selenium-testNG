import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest {

    String loginUrl = "http://localhost/websiteBanHang/user/dangnhap1.php";

    public void login(WebDriver driver) {
        driver.get(loginUrl);
        driver.findElement(By.name("username")).sendKeys("HHY");
        driver.findElement(By.name("password")).sendKeys("123");
        driver.findElement(By.name("dangnhap")).click();
    }

    @Test
    public void TC_LOGOUT_01_DangXuatThanhCong() {
        WebDriver driver = new ChromeDriver();

        login(driver);

        Assert.assertTrue(driver.getPageSource().contains("Đăng xuất"));

        driver.findElement(By.linkText("Đăng xuất")).click();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("dangnhap")
            || driver.getPageSource().contains("ĐĂNG NHẬP")
            || driver.getPageSource().contains("Đăng nhập")
        );

        driver.quit();
    }

    @Test
    public void TC_LOGOUT_02_KiemTraMatNutDangXuatSauKhiDangXuat() {
        WebDriver driver = new ChromeDriver();

        login(driver);

        driver.findElement(By.linkText("Đăng xuất")).click();

        String pageSource = driver.getPageSource();

        Assert.assertFalse(pageSource.contains("Đăng xuất"));

        driver.quit();
    }

    @Test
    public void TC_LOGOUT_03_KiemTraHienThiTrangDangNhapSauDangXuat() {
        WebDriver driver = new ChromeDriver();

        login(driver);

        driver.findElement(By.linkText("Đăng xuất")).click();

        String pageSource = driver.getPageSource();

        Assert.assertTrue(
            pageSource.contains("ĐĂNG NHẬP")
            || pageSource.contains("Tên đăng nhập")
            || pageSource.contains("Mật khẩu")
        );

        driver.quit();
    }
}