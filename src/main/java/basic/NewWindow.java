package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.Set;

public class NewWindow {
    public static void main(String[] args) {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Lay id window
        String mainId = driver.getWindowHandle();
        System.out.println("Main Id: " + mainId);

        By byBtnNewWin = By.id("openwindow");
        WebElement btnNewWin = wait.until(ExpectedConditions.elementToBeClickable(byBtnNewWin));
        btnNewWin.click();

        // List all id window
        // LinkedHashSet help to get first or last element
        Set<String> listId = driver.getWindowHandles();
        System.out.println("List all Id: " + listId);

        LinkedHashSet<String> getNewId = (LinkedHashSet<String>) listId;
        String newId = getNewId.getLast();
        System.out.println("New Id: " + newId);

        //Switch to new window
        driver.switchTo().window(newId);

        //In new window
        By byAllCourses = By.xpath("//h1[text()='All Courses']");
        WebElement lblAllCourse = wait.until(ExpectedConditions.visibilityOfElementLocated(byAllCourses));
        System.out.println("All Courses isDisplayed: " + lblAllCourse.isDisplayed());

        driver.quit();
    }
//    public static String getNewWindow(WebDriver driver) {
//        Set<String> listId = driver.getWindowHandles();
//        String newId = "";
//        for (String id : listId) {
//            newId = id;
//        }
//        return newId;
//    }
}

