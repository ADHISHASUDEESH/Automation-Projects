package basicprogram;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ScrollUPandDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.selenium.dev/");
		
		Actions act = new Actions(driver);
		
		//Scroll directly to bottom
		
		act.sendKeys(Keys.END).perform();
		Thread.sleep(4000);
		
		// Scroll directly to top
		act.sendKeys(Keys.HOME).perform();		
		
		//page down----->shows only a portion of the webpage at once (called the viewport).
		act.sendKeys(Keys.PAGE_DOWN).perform();
		Thread.sleep(4000);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		Thread.sleep(4000);
		
		
		//pageup
		act.sendKeys(Keys.PAGE_UP).perform();
		Thread.sleep(4000);
		
		//arrow down
		
		act.sendKeys(Keys.ARROW_DOWN).perform();
		Thread.sleep(4000);
		//arrow up
		
		act.sendKeys(Keys.ARROW_UP).perform();
		Thread.sleep(4000);
		
		driver.quit();
		

	}

}
