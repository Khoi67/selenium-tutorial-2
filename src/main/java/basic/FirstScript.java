package basic;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FirstScript {
    public static void main(String[] args) {
        // Tắt automation bar giảm khả năng website phát hiện trình duyệt đang được điều khiển bởi automation
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        //WARNING: Unable to find an exact match for CDP version 145, returning the closest version; found: 143
//        options.setBrowserVersion("143");

        WebDriver driver = new ChromeDriver(options);
        driver.get("https://demo1.cybersoft.edu.vn");
        driver.manage().window().maximize();

        driver.quit();
    }
}
