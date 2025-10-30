package basicprogram;
import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Multiple_Screenshot {

	public static void main(String[] args) throws IOException {
		
	     WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        driver.get("https://www.google.com");

	        // Taking multiple screenshots
	        for (int i = 1; i <= 3; i++) {
	            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	            File dest = new File("D:\\Screenshot_selenium\\webpage_" + i + ".png");
	            FileUtils.copyFile(src, dest);
	            System.out.println("Screenshot " + i + " saved.");
	        }
	        driver.quit();
	    }
	
	}


