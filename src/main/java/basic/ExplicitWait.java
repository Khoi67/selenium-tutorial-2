package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.NotFoundException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ExplicitWait {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
        driver.manage().window().maximize();

        //Wait
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        FluentWait<WebDriver> wait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofSeconds(1))
                .ignoring(NotFoundException.class);

        //presenceOf : chỉ cần hiển thị trong DOM kh cần visible ở trang web
        //visible : hiển thị trên trang web
        By byBtnStart = By.xpath("//button");
        WebElement btnStart = wait.until(ExpectedConditions.elementToBeClickable(byBtnStart));
        btnStart.click();

        By byTxtVisible = By.xpath("//h4[text()='Hello World!']");
        WebElement txtVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(byTxtVisible));

        //Verify point 1: Verify text display
        boolean isTxtDisplayed = txtVisible.isDisplayed();
        System.out.println(isTxtDisplayed);

        //VP2: Verify loading disappear
        By byLoadingProgress = By.id("loading");
        boolean isLoadingDisappeared = wait.until(ExpectedConditions.invisibilityOfElementLocated(byLoadingProgress));
        System.out.println(isLoadingDisappeared);

        driver.quit();

    }
}
