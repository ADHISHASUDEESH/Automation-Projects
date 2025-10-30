package basicprogram;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Date_Picker {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://jqueryui.com/datepicker/");

        // Switch to frame (because datepicker is inside iframe)
        driver.switchTo().frame(0);

        // Click on date picker field
        //WebElement dateField = driver.findElement(By.id("datepicker"));
        //dateField.click();

        // Select date 31 (from calendar table)
        //driver.findElement(By.xpath("//a[text()='31']")).click();
       driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("31/01/2025");
        System.out.println("Date is picked");  
        Thread.sleep(2000);
        driver.quit();
    }
}
