package basicprogram;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Screenshot_capture {

	public static void main(String[] args) throws IOException {
		
		WebDriver driver=new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com/");
		
		//<---------Screenshot Webpage------------->
		
		File src=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File dest=new File("D:\\Screenshot_selenium\\webpage.png");
		FileUtils.copyFile(src, dest);
		System.out.println("File copied to destination");
		
		//<---------Screenshot WebElement--------->

		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		WebElement submitbutton=driver.findElement(By.id("login-button"));
		File btnsrc=submitbutton.getScreenshotAs(OutputType.FILE);
		File btndest=new File("D:\\Screenshot_selenium\\button.png");
		FileUtils.copyFile(btnsrc,btndest);
		System.out.println("Web Element copied to destination");
	}

	}


