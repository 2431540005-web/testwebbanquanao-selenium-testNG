import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminLoginTest {

    String url = "http://localhost/websiteBanHang/admin/dangnhap.php";

    @Test
    public void TC_ADMIN_LOGIN_01_DangNhapThanhCong() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys("admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.name("dangnhap")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("trangchu.php"));

        driver.quit();
    }

    @Test
    public void TC_ADMIN_LOGIN_02_SaiMatKhau() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys("admin");
        driver.findElement(By.name("password")).sendKeys("999");
        driver.findElement(By.name("dangnhap")).click();

        Assert.assertTrue(driver.getPageSource().contains("Sai mật khẩu"));

        driver.quit();
    }

    @Test
    public void TC_ADMIN_LOGIN_03_TaiKhoanAdminKhongTonTai() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys("abcadmin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.name("dangnhap")).click();

        Assert.assertTrue(driver.getPageSource().contains("Tài khoản Admin không tồn tại"));

        driver.quit();
    }
}