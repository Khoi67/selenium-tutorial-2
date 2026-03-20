package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class Dropdown {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        WebElement carDropdownElement = driver.findElement(By.id("carselect"));
        Select selCarDropdown = new Select(carDropdownElement);
//        selCarDropdown.selectByValue("benz");
//        selCarDropdown.selectByVisibleText("Benz");
//        selCarDropdown.selectByIndex(1); // Tinh tu 0

        // Check default value option
        WebElement defaultOptionsEle = selCarDropdown.getFirstSelectedOption();
        System.out.println(defaultOptionsEle.getText());

        // Check list options
        List<String> listOptions = new ArrayList<>();
        List<WebElement> listElements = selCarDropdown.getOptions();
        for (WebElement element : listElements) {
            String option = element.getText();
            listOptions.add(option);
        }
        System.out.println(listOptions);

        Thread.sleep(2000);

        driver.quit();
    }
}
