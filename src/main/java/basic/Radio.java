package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Radio {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        // Dynamic locator cho Radio
        // %s sẽ dùng String.format để thay value vào
        String dynamicRadio = "//input[@type='radio' and @value='%s']";

        // Benz radio
        selectRadioValue(driver, dynamicRadio, "benz");

        Thread.sleep(3000);
        driver.quit();
    }
    public static void selectRadioValue(WebDriver driver, String dynamicLocator, String value) {
        String locator = String.format(dynamicLocator, value);
        By byRadBtn = By.xpath(locator);
        WebElement radBtn = driver.findElement(byRadBtn);
        radBtn.click();
    }
}
