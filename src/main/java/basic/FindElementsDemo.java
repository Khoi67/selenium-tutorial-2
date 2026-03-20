package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.util.List;

public class FindElementsDemo {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        ChromeDriver driver = new ChromeDriver(options);

        //Step 1: Go to demo1
        driver.get("https://demo1.cybersoft.edu.vn");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        List<WebElement> listCell = driver.findElements(By.xpath("//span[text()='C18']"));
        System.out.println(listCell.size());

        driver.quit();
    }
}
