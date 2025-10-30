package basicprogram;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_Practicce {

	public static void main(String[] args) {
		//1. initialize the chromebrowser
		WebDriver driver = new ChromeDriver();

		//2. maximize the browser window
		driver.manage().window().maximize();

		//3. open the main tab and navigate to google
		driver.get("https://www.google.com");

		//4. store the handle (ID) of the main window
		String mainWindowHandle = driver.getWindowHandle();

		//5. Switch to a new tab and navigate to youtube
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.youtube.com");

		//6. Open another new tab and navigate to gmail
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://www.gmail.com");

		//7. Display window details ...create a set
		Set<String> windowHandles = driver.getWindowHandles();

		//8. Loop through all open window handles (tabs)
		for (String handle : windowHandles) {
			// switch to the current window/tab
			driver.switchTo().window(handle);

			// print the window handle ID
			System.out.println("The window handle ID is :" + handle);

			// get and print the title of the current page
			String pageTitle = driver.getTitle();
			System.out.println("The Title is :" + pageTitle);

			// close all tabs except the main tab
			if (!handle.equals(mainWindowHandle)) {
				System.out.println("Closing tab: " + pageTitle);
				driver.close();
			}
		}

		//13. switch focus back to the main window
		driver.switchTo().window(mainWindowHandle);

		//14. print the title of the main window
		System.out.println("The main window title is :" + driver.getTitle());
	}
}
