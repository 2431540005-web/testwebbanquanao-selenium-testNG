import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.time.Duration;

import javax.imageio.ImageIO;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductManagementTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private File imageFile;

    private final String loginUrl =
            "http://localhost/websiteBanHang/admin/dangnhap.php";

    private final String addProductUrl =
            "http://localhost/websiteBanHang/admin/themsanpham.php";

    @BeforeMethod
    public void setUp() throws Exception {
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Tạo ảnh PNG tạm để upload.
        imageFile = Files.createTempFile(
                "product_test_",
                ".png"
        ).toFile();

        BufferedImage image = new BufferedImage(
                100,
                100,
                BufferedImage.TYPE_INT_RGB
        );

        ImageIO.write(image, "png", imageFile);

        loginAdmin();
    }

    private void loginAdmin() {
        driver.get(loginUrl);

        driver.findElement(By.name("username"))
                .sendKeys("admin");

        driver.findElement(By.name("password"))
                .sendKeys("123");

        driver.findElement(By.name("dangnhap"))
                .click();

        wait.until(webDriver ->
                webDriver.getCurrentUrl().contains("trangchu.php")
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("trangchu.php"),
                "Đăng nhập Admin không thành công."
        );
    }

    private void selectFirstCategory() {
        Select category = new Select(
                driver.findElement(By.name("DanhMuc"))
        );

        Assert.assertTrue(
                category.getOptions().size() > 1,
                "Bảng danh mục chưa có dữ liệu."
        );

        category.selectByIndex(1);
    }

    // ==================================================
    // TC_PRODUCT_01: Thêm sản phẩm thành công
    // ==================================================
    @Test
    public void TC_PRODUCT_01_ThemSanPhamThanhCong() {
        driver.get(addProductUrl);

        String productName =
                "Áo khoác Selenium " + System.currentTimeMillis();

        driver.findElement(By.name("TenSP"))
                .sendKeys(productName);

        driver.findElement(By.name("Gia"))
                .sendKeys("450000");

        driver.findElement(By.name("SoLuong"))
                .sendKeys("20");

        selectFirstCategory();

        driver.findElement(By.name("HinhAnh"))
                .sendKeys(imageFile.getAbsolutePath());

        driver.findElement(By.name("MoTa"))
                .sendKeys("Áo khoác nam màu đen");

        driver.findElement(By.name("them"))
                .click();

        wait.until(webDriver ->
                webDriver.getCurrentUrl().contains("trangchu.php")
        );

        Assert.assertTrue(
                driver.getPageSource().contains(productName),
                "Sản phẩm mới không xuất hiện trong danh sách."
        );
    }

    // ==================================================
    // TC_PRODUCT_02: Bỏ trống tên sản phẩm
    // ==================================================
    @Test
    public void TC_PRODUCT_02_BoTrongTenSanPham() {
        driver.get(addProductUrl);

        driver.findElement(By.name("Gia"))
                .sendKeys("250000");

        driver.findElement(By.name("SoLuong"))
                .sendKeys("15");

        selectFirstCategory();

        driver.findElement(By.name("HinhAnh"))
                .sendKeys(imageFile.getAbsolutePath());

        driver.findElement(By.name("them"))
                .click();

        WebElement nameInput =
                driver.findElement(By.name("TenSP"));

        String validationMessage =
                nameInput.getAttribute("validationMessage");

        Assert.assertNotNull(validationMessage);

        Assert.assertFalse(
                validationMessage.trim().isEmpty(),
                "Trình duyệt không yêu cầu nhập tên sản phẩm."
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("themsanpham.php"),
                "Form vẫn được gửi dù tên sản phẩm đang trống."
        );
    }

    // ==================================================
    // TC_PRODUCT_03: Bỏ trống giá sản phẩm
    // ==================================================
    @Test
    public void TC_PRODUCT_03_BoTrongGiaSanPham() {
        driver.get(addProductUrl);

        driver.findElement(By.name("TenSP"))
                .sendKeys("Dép Crocs Test");

        driver.findElement(By.name("SoLuong"))
                .sendKeys("10");

        selectFirstCategory();

        driver.findElement(By.name("HinhAnh"))
                .sendKeys(imageFile.getAbsolutePath());

        driver.findElement(By.name("them"))
                .click();

        WebElement priceInput =
                driver.findElement(By.name("Gia"));

        String validationMessage =
                priceInput.getAttribute("validationMessage");

        Assert.assertNotNull(validationMessage);

        Assert.assertFalse(
                validationMessage.trim().isEmpty(),
                "Trình duyệt không yêu cầu nhập giá bán."
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("themsanpham.php"),
                "Form vẫn được gửi dù giá sản phẩm đang trống."
        );
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }

        if (imageFile != null && imageFile.exists()) {
            imageFile.delete();
        }
    }
}