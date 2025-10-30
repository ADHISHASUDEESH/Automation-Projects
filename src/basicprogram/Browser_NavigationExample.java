package basicprogram;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser_NavigationExample {

	public static void main(String[] args) 
	{
	
		//  Launch browser
		WebDriver driver=new ChromeDriver();
		
		//Maximize window
		driver.manage().window().maximize();
		
		// 1. Start at Google
		driver.get("https://google.com");
		
		//2. Navigate to Wikipedia
		driver.navigate().to("https://wikipedia.org");
		
		//3. Go back
		 driver.navigate().back();
		 
		//Print title and URL
		   System.out.println("After Back:");
		   System.out.println("The title is :"+driver.getTitle());
		   System.out.println("The CurrentUrl is :"+driver.getCurrentUrl());
		   
		//4. Move forward
		   driver.navigate().forward();
		   
		//Print title and URL
		   
		   System.out.println("After Forward:");
		   System.out.println("The title is :"+driver.getTitle());
		   System.out.println("The CurrentUrl is :"+driver.getCurrentUrl());
		   
		   // 6. Refresh page
	        driver.navigate().refresh();

	        // 7. Close all windows
	        driver.quit();
		   
		   
		
		
		
		
		
		
		
	}

}
