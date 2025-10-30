package basicprogram;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Keyboard_Actions {
                                                      //week 20 class 8/9/2025
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
WebDriver driver=new ChromeDriver();

driver.manage().window().maximize();

driver.get("https://text-compare.com/");

//implicit wait

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

//Locate the textarea

driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("Learning keyboard Events");

Actions act= new Actions(driver);

//CTRL A

act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();

//CTRL C

act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();

//TAB

act.keyDown(Keys.TAB).keyUp(Keys.TAB);

//CRTL V

act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();

//CTRL+SFHIT+F

//act.keyDown(Keys.CONTROL).keyDown(Keys.SHIFT).sendKeys("A").keyUp(Keys.CONTROL).keyUp(Keys.SHIFT).perform();

driver.quit();

	}

}
