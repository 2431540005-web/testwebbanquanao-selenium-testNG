import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RegisterTest {

    String url = "http://localhost/websiteBanHang/user/dangki.php";

    String usernameMoi = "testdk" + System.currentTimeMillis();

    @Test
    public void TC_REGISTER_01_DangKyThanhCong() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys(usernameMoi);
        driver.findElement(By.name("password")).sendKeys("123456");
        driver.findElement(By.name("hoten")).sendKeys("Test User");
        driver.findElement(By.name("email")).sendKeys(usernameMoi + "@gmail.com");
        driver.findElement(By.name("phone")).sendKeys("0912345678");
        driver.findElement(By.name("dangky")).click();

        Assert.assertTrue(driver.getCurrentUrl().contains("dangnhap1.php"));

        driver.quit();
    }

    @Test(dependsOnMethods = "TC_REGISTER_01_DangKyThanhCong")
    public void TC_REGISTER_02_TenDangNhapDaTonTai() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys(usernameMoi);
        driver.findElement(By.name("password")).sendKeys("123456");
        driver.findElement(By.name("hoten")).sendKeys("Test User");
        driver.findElement(By.name("email")).sendKeys(usernameMoi + "@gmail.com");
        driver.findElement(By.name("phone")).sendKeys("0912345678");
        driver.findElement(By.name("dangky")).click();

        Assert.assertTrue(driver.getPageSource().contains("Tên đăng nhập đã tồn tại"));

        driver.quit();
    }

    @Test
    public void TC_REGISTER_03_EmailSaiDinhDang() {
        WebDriver driver = new ChromeDriver();

        driver.get(url);

        driver.findElement(By.name("username")).sendKeys("testemail" + System.currentTimeMillis());
        driver.findElement(By.name("password")).sendKeys("123456");
        driver.findElement(By.name("hoten")).sendKeys("Test User");
        driver.findElement(By.name("email")).sendKeys("abc");
        driver.findElement(By.name("phone")).sendKeys("0912345678");
        driver.findElement(By.name("dangky")).click();

        String validationMessage = driver.findElement(By.name("email")).getAttribute("validationMessage");
        Assert.assertTrue(validationMessage.length() > 0);

        driver.quit();
    }
}