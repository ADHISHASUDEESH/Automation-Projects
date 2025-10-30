package basicprogram;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_Handling1 {



	public static void main(String[] args) {
	
		WebDriver driver=new ChromeDriver();

		//url launch
		
		driver.get("https://webdriveruniversity.com/");
		
		//open the links
		
		WebElement Contactus=driver.findElement(By.xpath("//h1[text()='CONTACT US']"));
		Contactus.click();
		
		WebElement LoginPortal=driver.findElement(By.xpath("//h1[text()='LOGIN PORTAL']"));
		LoginPortal.click();
		
		String parent=driver.getWindowHandle();//parent window or tab
		System.out.println("Parent is :"+parent);
		
		Set<String> allwindows=driver.getWindowHandles();//all windows --including parent tab
		String title="";
		for (String temp:allwindows)
		{
			//parent in edukanda athina exclude cheyanam baki ella window yum display cheyanam
			if(!temp.equals(parent))
			{
				
			System.out.println("All windows :"+temp);
			driver.switchTo().window(temp);
			
			title=driver.getTitle();
			System.out.println("current url is"+driver.getCurrentUrl());
			System.out.println("----------");
			
			
		}	
			if(title.equals("WebDriver | Login Portal"))
			{
				WebElement uname=driver.findElement(By.id("text"));
				uname.sendKeys("USERNAME");
			}
			
			if(title.equals("WebDriver | Contact Us"))
			{
				WebElement fname=driver.findElement(By.name("first_name"));
				fname.sendKeys("FIRSTNAME");
			}
			}
		driver.switchTo().window(parent);
		System.out.println("current url is"+driver.getCurrentUrl());
	}

}
