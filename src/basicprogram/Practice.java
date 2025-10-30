package basicprogram;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Practice {

	public static void main(String[] args) {
		
		//Launch chromebrowser
		
		WebDriver driver=new ChromeDriver();
		
		//Open Google drive
		
		driver.get("https://www.flipkart.com");
		driver.manage().window().maximize();
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		//for each loop
for(WebElement link:links)
{
	System.out.println(link.getText());
}
		System.out.println("Lauched Google");
		
		driver.quit();
	}

}
