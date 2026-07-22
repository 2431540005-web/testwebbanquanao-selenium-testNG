import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SearchProductTest {

    WebDriver driver;
    WebDriverWait wait;

    String loginUrl =
            "http://localhost/websiteBanHang/user/dangnhap1.php";

    String homeUrl =
            "http://localhost/websiteBanHang/user/trangchu.php";

    @BeforeMethod
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(10));

        login();
    }

    private void login() {

        driver.get(loginUrl);

        driver.findElement(By.name("username"))
                .sendKeys("HHY");

        driver.findElement(By.name("password"))
                .sendKeys("123");

        driver.findElement(By.name("dangnhap"))
                .click();

        wait.until(d ->
                d.getCurrentUrl().contains("trangchu.php"));
    }

    // ============================================
    // TC_SEARCH_01
    // ============================================
    @Test
    public void TC_SEARCH_01_TimAoKhoac() {

        driver.get(homeUrl);

        driver.findElement(By.name("tukhoa"))
                .sendKeys("Áo khoác");

        driver.findElement(By.cssSelector("button[type='submit']"))
                .click();

        Assert.assertTrue(
                driver.getPageSource().contains("Áo khoác")
        );
    }

    // ============================================
    // TC_SEARCH_02
    // ============================================
    @Test
    public void TC_SEARCH_02_TimQuanJean() {

        driver.get(homeUrl);

        driver.findElement(By.name("tukhoa"))
                .sendKeys("Quần jean");

        driver.findElement(By.cssSelector("button[type='submit']"))
                .click();

        Assert.assertTrue(
                driver.getPageSource().contains("Quần jean")
        );
    }

    // ============================================
    // TC_SEARCH_03
    // ============================================
    @Test
    public void TC_SEARCH_03_KhongTimThay() {

        driver.get(homeUrl);

        driver.findElement(By.name("tukhoa"))
                .sendKeys("abcxyz");

        driver.findElement(By.cssSelector("button[type='submit']"))
                .click();

        Assert.assertTrue(
                driver.getPageSource().contains(
                        "Không tìm thấy sản phẩm nào phù hợp!"
                )
        );
    }

    @AfterMethod
    public void tearDown() {

        if(driver!=null){
            driver.quit();
        }

    }

}