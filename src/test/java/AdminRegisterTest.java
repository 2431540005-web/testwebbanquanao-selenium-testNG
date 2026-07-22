import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AdminRegisterTest {

    String url = "http://localhost/websiteBanHang/admin/dangki.php";

    @Test
    public void TC_ADMIN_REGISTER_01_DangKyThanhCong() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys("admintest01");
        driver.findElement(By.name("password")).sendKeys("123");
        driver.findElement(By.name("fullname")).sendKeys("Admin Test");
        driver.findElement(By.name("dangki")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("dangnhap.php"));

        driver.quit();
    }

    @Test
    public void TC_ADMIN_REGISTER_02_TenDangNhapDaTonTai() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys("admintest01");
        driver.findElement(By.name("password")).sendKeys("123");
        driver.findElement(By.name("fullname")).sendKeys("Admin Test");
        driver.findElement(By.name("dangki")).click();

        Assert.assertTrue(driver.getPageSource().contains("Tài khoản bạn đăng ký đã tồn tại"));

        driver.quit();
    }

    @Test
    public void TC_ADMIN_REGISTER_03_BoTrongUsername() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("password")).sendKeys("123");
        driver.findElement(By.name("fullname")).sendKeys("Admin Test");
        driver.findElement(By.name("dangki")).click();

        String validationMessage = driver.findElement(By.name("username")).getAttribute("validationMessage");

        Assert.assertTrue(validationMessage.length() > 0);

        driver.quit();
    }
}