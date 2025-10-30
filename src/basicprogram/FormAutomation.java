package basicprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FormAutomation {

	public static void main(String[] args) throws InterruptedException {
		
		 WebDriver driver = new ChromeDriver();
		 
	        driver.manage().window().maximize();
	        
	        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");

	        // Fill out form using different locators
	        
	        driver.findElement(By.id("name")).sendKeys("John Doe"); // id
	        driver.findElement(By.name("email")).sendKeys("johndoe@test.com"); // name
	        driver.findElement(By.xpath("//input[@id='mobile']")).sendKeys("9876543210"); // xpath
	        driver.findElement(By.cssSelector("input#subjects")).sendKeys("Selenium Automation"); // cssSelector


	        // Select gender (Radio button)
	        
	        driver.findElement(By.xpath("//input[@type='radio' and @class='form-check-input mt-0'and following-sibling::label[text()='Female']]")).click();
	        //driver.findElement(By.xpath("//input[@type='radio' and @value='Female']")).click();
	      
	        // Select checkbox
	        
	        //driver.findElement(By.id("hobbies")).click();
	        driver.findElement(By.xpath("//input[@type='checkbox' and @class='form-check-input mt-0'and following-sibling::label[text()='Reading']]")).click();
	     
	        // Upload file
	        
	        WebElement upload = driver.findElement(By.id("picture"));
	        upload.sendKeys("C:\\sample\\test.png");
	        
	        // Date of Birth
	        
	        driver.findElement(By.xpath("//input[@id='dob']")).sendKeys("31-01-2025");
	        
	        // Address field
	        
	        driver.findElement(By.xpath("//textarea[@id='picture']")).sendKeys("123 Main Street, India");
	        
	     // ---- Select State ----
	        
	        WebElement stateDropdown = driver.findElement(By.cssSelector("select[id='state']"));
	        
	        //create a Select object
	        
	        Select select =new Select(stateDropdown);
	        
	        //select by visible text
	        select.selectByVisibleText("NCR");
	        
     // ---- Select City ----
	        
	        WebElement cityDropdown = driver.findElement(By.cssSelector("select[id='city']"));
	        
	        //create a Select object
	        
	        Select selects =new Select(cityDropdown);
	        
	        //select by visible text
	        selects.selectByVisibleText("Agra");
	        
	       System.out.println("Succeesfully");
	       //WebElement btn=driver.findElement(By.xpath("//input[@value='Login']"));
	       //JavascriptExecutor js= (JavascriptExecutor)driver;
	      // js.executeScript("arguments[0].click();",btn);
	       driver.findElement(By.linkText("Login")).click();
	        //driver.quit();
	        
	        
	}

}
