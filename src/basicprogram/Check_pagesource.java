package basicprogram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Check_pagesource {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		
		//open https://www.selenium.dev
		
		driver.get("https://www.selenium.dev");
		
		//use getpagesource() to get HTML source
		
		String pagesource= driver.getPageSource();
		System.out.println("page source"+pagesource);
		
		//check if it contains("Selenium automates browsers. That's it!"
		
	/*	if(pagesource.contains("Selenium automates browsers. That's it!"))
			
//contains() is a method of the String class in Java.
//It checks if a specific substring (text) exists inside the given string.
//Returns:
//true → if the text is found.
//false → if the text is not found.
			
		{
			System.out.println("Text Found");
		}
		else
		{
			System.out.println("Text not Found");
		}*/

	}

}
