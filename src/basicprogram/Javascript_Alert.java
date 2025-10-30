package basicprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascript_Alert {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");

		//simple alert msg

		driver.findElement(By.xpath("//button[text()='Alert']")).click();
		//Thread.sleep(3000);
		driver.switchTo().alert().accept();
		System.out.println("Handled simple alert");
		

		//simple alert msg with wait

		driver.findElement(By.xpath("//button[text()='Click Me']")).click();
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
		System.out.println("Handled simple alert with wait");


		//confirm alert msg
		
		driver.findElement(By.xpath("//button[@class='btn btn-primary']")).click();
		Thread.sleep(5000);
		driver.switchTo().alert().dismiss();
		System.out.println("Handled confirmation alert");
		
       //prompt msg
		
		driver.findElement(By.xpath("//button[@onclick='myPromp()']")).click();
		//Thread.sleep(5000);
		driver.switchTo().alert().sendKeys("Tester");
		driver.switchTo().alert().dismiss();
		System.out.println("Handled prompt alert");
		
		
	}

}
