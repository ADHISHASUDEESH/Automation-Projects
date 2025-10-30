package basicprogram;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Handling1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();
		
driver.get("https://www.tutorialspoint.com/selenium/practice/alerts.php");

//simple alert msg

driver.findElement(By.xpath("//button[text()='Alert']")).click();
//Thread.sleep(3000);
driver.switchTo().alert().accept();
System.out.println("Handled simple alert");
/*WebElement button=driver.findElement(By.xpath("//button[text()='Alert']"));
button.click();
Alert popup=driver.switchTo().alert();
Thread.sleep(3000);
popup.accept();*/

//simple alert msg with wait

driver.findElement(By.xpath("//button[text()='Click Me']")).click();
Thread.sleep(5000);
driver.switchTo().alert().accept();
System.out.println("Handled simple alert with wait");

//confirm alert msg
driver.findElement(By.xpath("//button[text()='Click Me']")).click();
Thread.sleep(5000);
driver.switchTo().alert().dismiss();
System.out.println("Handled confirmation alert");

/*WebElement button=driver.findElement(By.xpath("//button[text()='Click Me']"));
button.click();
Alert popup=driver.switchTo().alert();
Thread.sleep(3000);
//System.out.println(popup.getText());
popup.accept();*/

	}

}
