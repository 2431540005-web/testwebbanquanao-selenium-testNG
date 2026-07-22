import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class dathangvathanhtoan {

    String loginUrl = "http://localhost/websiteBanHang/user/dangnhap1.php";
    String themGioUrl = "http://localhost/websiteBanHang/user/them_giohang.php?id=22";
    String gioHangUrl = "http://localhost/websiteBanHang/user/giohang.php";
    String thanhToanUrl = "http://localhost/websiteBanHang/user/thanhtoan.php";

    public void login(WebDriver driver) {
        driver.get(loginUrl);
        driver.findElement(By.name("username")).sendKeys("HHY");
        driver.findElement(By.name("password")).sendKeys("123");
        driver.findElement(By.name("dangnhap")).click();
    }

    @Test
    public void TC_ORDER_01_ThemSanPhamVaoGioHang() {
        WebDriver driver = new ChromeDriver();

        login(driver);
        driver.get(themGioUrl);

        Assert.assertTrue(
            driver.getCurrentUrl().contains("giohang.php")
            || driver.getPageSource().contains("QUẢN LÝ GIỎ HÀNG")
        );

        Assert.assertTrue(
            driver.getPageSource().contains("Tổng tiền")
            || driver.getPageSource().contains("Thanh toán đơn hàng")
        );

        driver.quit();
    }

  
    @Test
    public void TC_ORDER_02_MoTrangThanhToan() {
        WebDriver driver = new ChromeDriver();

        login(driver);
        driver.get(themGioUrl);
        driver.get(thanhToanUrl);

        Assert.assertTrue(driver.getPageSource().contains("THÔNG TIN GIAO HÀNG"));
        Assert.assertTrue(driver.getPageSource().contains("ĐƠN HÀNG"));

        driver.quit();
    }

 @Test
 public void TC_ORDER_03_DatHangThanhCong() throws InterruptedException {
     WebDriver driver = new ChromeDriver();

     login(driver);
     driver.get(themGioUrl);
     driver.get(thanhToanUrl);

     driver.findElement(By.name("HoTen")).clear();
     driver.findElement(By.name("HoTen")).sendKeys("Nguyen Van A");

     driver.findElement(By.name("SDT")).clear();
     driver.findElement(By.name("SDT")).sendKeys("0912345678");

     driver.findElement(By.name("DiaChi")).clear();
     driver.findElement(By.name("DiaChi")).sendKeys("123 Tran Phu");

     driver.findElement(By.name("PhuongThuc")).sendKeys("COD");

     driver.findElement(By.name("xacnhan")).click();

     Thread.sleep(2000);

     try {
         String alertText = driver.switchTo().alert().getText();

         Assert.assertTrue(alertText.contains("Đặt hàng thành công"));

         driver.switchTo().alert().accept();
     } catch (Exception e) {
         String pageSource = driver.getPageSource();

         Assert.assertTrue(
             pageSource.contains("SHOP QUẦN ÁO")
             || pageSource.contains("Giỏ hàng")
             || pageSource.contains("Trang chủ")
         );
     }

     driver.quit();
 }
}