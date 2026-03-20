package basic;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Table {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        WebDriver driver = new ChromeDriver(options);

        driver.get("https://www.letskodeit.com/practice");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        String tableLocator = "//table[@id='product']";
        String value = getTableValue(driver, tableLocator, 1, 2);
        System.out.println(value);

        driver.quit();
    }

    /**
     *
     * @param tableLocator
     * @param row: row data index (first row)
     * @param col: col data index (first column)
     */
//    public static String getTableValue(WebDriver driver, String tableLocator, int row, int col) {
//        // Exclude header
//        int actualRow = row + 1;
//        // xpath //table[@id='product']/tbody/tr[%d]/td[%d]
//        String cellDynamicLocator = tableLocator + "/tbody/tr[%d]/td[%d]";
//        String cellLocator = String.format(cellDynamicLocator, actualRow, col);
//        WebElement cellElement = driver.findElement(By.xpath(cellLocator));
//        return cellElement.getText();
//    }
    public static String getTableValue(WebDriver driver, String tableLocator, int row, int col) {
        // Exclude header (tr[not ./th])
        String cellDynamicLocator = tableLocator + "/tbody/tr[not (./th)][%s]/td[%s]";
        String cellLocator = String.format(cellDynamicLocator, row, col);
        WebElement cellElement = driver.findElement(By.xpath(cellLocator));
        return cellElement.getText();
    }
}
