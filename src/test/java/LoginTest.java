import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    String url = "http://localhost/websiteBanHang/user/dangnhap1.php";

    @Test
    public void TC_LOGIN_01_DangNhapThanhCong() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys("HHY");
        driver.findElement(By.name("password")).sendKeys("123");
        driver.findElement(By.name("dangnhap")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("trangchu.php"));

        driver.quit();
    }

    @Test
    public void TC_LOGIN_02_SaiMatKhau() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys("HHY");
        driver.findElement(By.name("password")).sendKeys("999");
        driver.findElement(By.name("dangnhap")).click();

        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("Mật khẩu không chính xác"));

        driver.quit();
    }

    @Test
    public void TC_LOGIN_03_TaiKhoanKhongTonTai() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys("abcxyz");
        driver.findElement(By.name("password")).sendKeys("123");
        driver.findElement(By.name("dangnhap")).click();

        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("Tài khoản này không tồn tại"));

        driver.quit();
    }
}