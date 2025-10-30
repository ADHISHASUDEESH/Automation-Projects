package basicprogram;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screendhot_Example {

	public static void main(String[] args) throws IOException {
		
		   WebDriver driver = new ChromeDriver();

	       // WebDriver Command 1: Maximize window
	        driver.manage().window().maximize();

	        // Wait Command: Implicit Wait
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	        // WebDriver Command 2: Navigate to URL
	        driver.get("https://www.saucedemo.com/");

	        // <--------- Capture Screenshot ----------->
	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        File dest = new File("D:\\Screenshot_selenium\\saucedemo.png");
	        FileUtils.copyFile(src, dest);

	        System.out.println("Screenshot captured and saved successfully.");

	        driver.quit();
	    }
	

	}


