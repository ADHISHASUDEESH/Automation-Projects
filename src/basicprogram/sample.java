package basicprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class sample {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open the form webpage
        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php"); // 🔹 replace with actual local path or URL

        // Name
       driver.findElement(By.xpath("//input[@id='name']")).clear();
        driver.findElement(By.xpath("//input[@id='name']")).sendKeys("John Doe");

        // Email
        driver.findElement(By.xpath("//input[@type='email']")).clear();
        driver.findElement(By.xpath("//input[@type='email']")).sendKeys("johndoe@test.com");

        // Gender - Male
        driver.findElement(By.xpath("//input[@id='gender']")).click();
      //label[text()='Female']
      //input[@id='gender']
        
        // Mobile
        driver.findElement(By.xpath("//input[@id='mobile']")).clear();
        driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys("9876543210");

        // Date of Birth
        driver.findElement(By.xpath("//input[@id='dob']")).sendKeys("31-01-50814");

        // Subjects
        driver.findElement(By.xpath("//input[@id='subjects']")).clear();
        driver.findElement(By.xpath("//input[@id='subjects']")).sendKeys("Selenium Automation");

        // Hobbies - Reading
        driver.findElement(By.xpath("//input[@type='checkbox']")).click();
         
        // Upload picture
        WebElement uploadFile = driver.findElement(By.xpath("//input[@id='picture']"));
        uploadFile.sendKeys("C:\\sample\\test.png"); // 🔹 Change file path

        // Current Address
        driver.findElement(By.xpath("//textarea[@placeholder='Currend Address']")).sendKeys("NCR, India");

        // State
        driver.findElement(By.xpath("//select[@id='state']")).click();
        driver.findElement(By.xpath("//option[text()='NCR']")).click();

        // City
        driver.findElement(By.xpath("//select[@id='city']")).click();
        driver.findElement(By.xpath("//option[text()='Delhi']")).click();

        // Submit
        driver.findElement(By.xpath("//button[text()='Login']")).click();

        Thread.sleep(3000);
        driver.quit();
    }
}
