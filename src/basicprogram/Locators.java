package basicprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.WebElement;


public class Locators {

	public static void main(String[] args) throws InterruptedException {

WebDriver driver=new ChromeDriver();
driver.get("https://practicetestautomation.com/practice-test-login/");

//1.ID

driver.findElement(By.id("username")).sendKeys("student");
driver.findElement(By.id("password")).sendKeys("Password123");
/*WebElement password= driver.findElement(By.id("password"));
password.sendKeys("secret_sauce");*/
driver.findElement(By.id("submit")).click();
//Thread.sleep(3000);
//2.NAME
/*
driver.findElement(By.name("user-name")).sendKeys("standard_user");
driver.findElement(By.name("password")).sendKeys("secret_sauce");
driver.findElement(By.id("login-button")).click();*/

//3.CLASS NAME

//driver.findElement(By.className("form_input")).sendKeys("standard_user");
//driver.findElement(By.name("password")).sendKeys("secret_sauce");
//driver.findElement(By.className("btn_action")).click();

//4.LINKTEXT
//WebElement link=driver.findElement(By.linkText("Log out"));
//link.click();

//5.PARTIALTEXT
driver.findElement(By.partialLinkText("Log")).click();

//6.
//driver.quit();
	}
	

}
