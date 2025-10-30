package basicprogram;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Scripts {
	
	public static void main(String[] args) throws InterruptedException {
	 
		WebDriver driver=new ChromeDriver();
		
		//Step A:Open the Website
		/*
		  driver.get("https://the-internet.hackerearth.com/");
		  Thread.sleep(2000);
		  String title=driver.getTitle();
		  System.out.println("The Title is :" +title);
		  
		  //Step B:Click on the form Authentication link
		  
		  WebElement FormAutLink=driver.findElement(By.linkText("Form Authentication"));
		  FormAutLink.click();
		  Thread.sleep(2000);
		  
		  //Capture heading before login
		  
		  String BeforeheadingLogin =driver.findElement(By.tagName("h2")).getText();
		  System.out.println("The heading before login : "+BeforeheadingLogin);
		  
		  //Step C: Go to LOgin page
		 // driver.get("https://the-internet.hackerearth.com/login");
		  
		  driver.findElement(By.id("email-login")).sendKeys("Anju@gmail.com");
		  driver.findElement(By.id("password-login")).sendKeys("Demo@123")
		  driver.findElement(By.id("loginSubmit")).click();
		  
		  //Capture heading after login
		  Thread.sleep(2000);
		  String afterheadingLogin=driver.findElement(By.linkText("HackerEarth")).getText();
		  Thread.sleep(2000);
		  System.out.println("The heading after login :"+afterheadingLogin);
		 */
	//<------------------------------------------------------------------------------------------------->	  
		  //Task1
		//retrieve webpage Title
		
		driver.get("https://projects.hackerearth.com/p2/index.html");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//wait until the page contains Welcome to Our Website
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 wait.until(ExpectedConditions.titleContains("Blog - HE")); 
		 String webpageTitle = driver.getTitle();
		 System.out.println("The webpage title is :"+webpageTitle);
		 Thread.sleep(5000);
		 
		 
		 //retrieve and return pagetitle
		 String pageTitle = driver.findElement(By.tagName("h1")).getText();
		 System.out.println("The pagetitle is: "+pageTitle);
		  
		 
		 //Task2
		 //Extract Profile Page Details
		// WAIT for navigation bar to be visible
		
		 wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("nav")));
		 WebElement profilelink=driver.findElement(By.linkText("Profile"));
		 profilelink.click();
		 System.out.println(driver.getCurrentUrl());
		 
		  // WAIT for profile page to load (URL contains "profile")
		 wait.until(ExpectedConditions.urlContains("profile"));
		 
		 //Extract the current url and headertext
		 
		 String url=driver.getCurrentUrl();
		 System.out.println("The current url : "+url);
		 String headertext=driver.findElement(By.tagName("h2")).getText();
		 System.out.println("The header text is :"+headertext);
		 
//Return profile details
		 
		 List<String> Profiledetails=new ArrayList<>();
		 Profiledetails.add(url);
		 Profiledetails.add(headertext);
		 System.out.println(Profiledetails);
		 
		 // Task 3: Retrieve Profile Details from the Profile Page
		 
		 //Ensure we are on the profile page
		 if(!driver.getCurrentUrl().contains("profile"))
		 {
			 System.out.println("The page is not loaded");
			 driver.get("https://projects.hackerearth.com/p2/index.html#/profile");
		 }
		
			//Click on the view details button
		 
		 WebElement viewdetailsbuttn=driver.findElement(By.linkText("View Details"));
		 viewdetailsbuttn.click();
		 
		 //wait the url contains details
		 wait.until(ExpectedConditions.urlContains("details"));
		 
		 
		 //capture the profile details field
		 
		 String name=driver.findElement(By.xpath("//section[2]//p[1]")).getText();
		 System.out.println(name);
		 String Email=driver.findElement(By.xpath("//p[2]")).getText();
		 System.out.println(Email);
		 String Phone=driver.findElement(By.xpath("//p[3]")).getText();
		 System.out.println(Phone);
		 String Address=driver.findElement(By.xpath("//p[4]")).getText();
		 System.out.println(Address);
		
		 List<String> profiledata=new ArrayList<>();
		 profiledata.add(name);
		 profiledata.add(Email);
		 profiledata.add(Phone);
		 profiledata.add(Address);
		
		 System.out.println(profiledata);
		 
		 WebElement pdtowner=wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("p")));
		 String owner=pdtowner.getText();
		 WebElement profileheader=wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h2")));
		 String header=profileheader.getText();
		 
		 
		 List<String> profiledata1=new ArrayList<>();
		 profiledata1.add(header);
		 profiledata1.add(owner);
		 System.out.println(profiledata1);
	}
}
