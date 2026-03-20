package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Checkboxes {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);

        //Step 1: Go to demo1
        driver.get("https://the-internet.herokuapp.com/checkboxes");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        // Checked
        By byChkBox1 = By.xpath("(//input[@type='checkbox'])[1]");
        setCheckBox(driver, byChkBox1, true);

        Thread.sleep(3000);

        // Unchecked
        By byChkBox2 = By.xpath("(//input[@type='checkbox'])[2]");
        setCheckBox(driver, byChkBox2, false);

        Thread.sleep(3000);

        driver.quit();
    }

    /**
     * Click on checkbox
     * @param driver
     * @param locator
     * @param status true(Selected), false(Unselected)
     */
    public static void setCheckBox(WebDriver driver, By locator, boolean status) {
        WebElement chkBox = driver.findElement(locator);
        boolean isSelected = chkBox.isSelected();
        if (status != isSelected) {
            chkBox.click();
        }
    }
}
