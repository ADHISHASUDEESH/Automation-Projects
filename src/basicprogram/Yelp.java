package basicprogram;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Yelp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//Launch the browser
		
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();

//create the WebDriverWait

WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(10));

//open the website

driver.get("https://www.yelp.com/");

//click on login  the WAIT for the login page to load
Thread.sleep(5000);
WebElement Login=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Log In']")));
Thread.sleep(2000);
Login.click();
	}

}
