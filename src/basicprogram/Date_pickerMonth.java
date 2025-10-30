
package basicprogram;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Date_pickerMonth {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoqa.com/date-picker");

        
        
        //locate input field
        
        driver.findElement(By.id("datePickerMonthYearInput")).click();
        
        
        //locate year
        
        WebElement year=driver.findElement((By.className("react-datepicker__year-select")));
        year.click();
        year.sendKeys("2025");
        
        //locate month
        WebElement month=driver.findElement((By.className("react-datepicker__month-select")));
        month.click();
        month.sendKeys("october");
        
        //locate day
        WebElement day=driver.findElement((By.xpath("//div[contains(@class,'react-datepicker__day react-datepicker__day--015')]")));
      day.click();
      /*  // Switch to frame (because datepicker is inside iframe)
        driver.switchTo().frame(0);

        // Click on date picker field to open calendar
        WebElement dateField = driver.findElement(By.id("datepicker"));
        dateField.click();

        // Target date
        String targetMonth = "May";
        String targetYear = "2025";
        String targetDay = "31";

        // Loop until correct month and year are displayed
        while (true) {
            // Get current displayed month and year from calendar header
            String month = driver.findElement(By.className("ui-datepicker-month")).getText();
            String year = driver.findElement(By.className("ui-datepicker-year")).getText();

            if (month.equals(targetMonth) && year.equals(targetYear)) {
                break; // stop when we reach May 2025
            } else {
                // Click on "Next" button to move month forward
                driver.findElement(By.xpath("//a[@title='Next']")).click();
                Thread.sleep(500);
            }
        }

        // Select the target day (31)
        driver.findElement(By.xpath("//a[text()='" + targetDay + "']")).click();

        System.out.println("Date is picked: " + targetDay + "/" + targetMonth + "/" + targetYear);

        Thread.sleep(2000);*/
        
        
       // driver.quit();
    }
}

