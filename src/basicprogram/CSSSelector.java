package basicprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSSelector {

	public static void main(String[] args) {
	
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");

		//1.ID SELECTOR----->#Idvalue
		
		//driver.findElement(By.cssSelector("#user-name")).sendKeys("standard_user");

		//2.CLASS SELECTOR----->.classnamevalue (not compound value)
		
		//driver.findElement(By.cssSelector(".input_error")).sendKeys("standard_user");
		
		//3.Tag +ID SELECTOR---->tagname#idvalue
		
		//driver.findElement(By.cssSelector("input#user-name")).sendKeys("standard_user");
		
		//4.Tag+ CLASS SELECTOR----->tagname.classnameValue
		
		//driver.findElement(By.cssSelector("input.input_error")).sendKeys("standard_user");

		//5.Tag+Attribute SELECTOR----->tag[attribute='value']
		
		//driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("standard_user");
		
		//6.Tag+class+Attribute Selector---->tagname.classnamevalue[attribute='value']
		
		driver.findElement(By.cssSelector("input.input_error[placeholder='Username']")).sendKeys("standard_user");
		
		//driver.quit();
	}

}
