package movies;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.UUID;

public class RegisterTest {
    public static void main(String[] args) throws InterruptedException {

        String account = UUID.randomUUID().toString();
        String email = account + "@example.com";

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);

        // Khong nen mix giua implicit vs explicit wait
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        //Step 1: Go to demo1
        driver.get("https://demo1.cybersoft.edu.vn");
        driver.manage().window().maximize();

        //Step 2: Click on "Đăng ký" link
        By byLnkRegister = By.xpath("//a[@href='/sign-up']");
        WebElement lnkRegister = driver.findElement(byLnkRegister);
        lnkRegister.click();

        //Step 3: Enter account name
        By byTxtAccount = By.id("taiKhoan");
        WebElement txtAccount = driver.findElement(byTxtAccount);
        txtAccount.sendKeys(account);

        //Step 4: Enter password
        By byTxtPassword = By.id("matKhau");
        WebElement txtPassword = driver.findElement(byTxtPassword);
        txtPassword.sendKeys("Test123@");

        //Step 5: Re-enter password
        By byTxtConfirmPassword = By.id("confirmPassWord");
        WebElement txtConfirmPassword = driver.findElement(byTxtConfirmPassword);
        txtConfirmPassword.sendKeys("Test123@");

        //Step 6: Enter full name
        By byTxtFullname = By.id("hoTen");
        WebElement txtFullname = driver.findElement(byTxtFullname);
        txtFullname.sendKeys("Khoi Do");

        //Step 7: Enter email
        By byTxtEmail = By.id("email");
        WebElement txtEmail = driver.findElement(byTxtEmail);
        txtEmail.sendKeys(email);

        //Step 8: Click "Đăng ký" button
        By byBtnRegister = By.xpath("//button[@type='submit']");
        WebElement btnRegister = driver.findElement(byBtnRegister);
        btnRegister.click();

        driver.quit();
    }
}
