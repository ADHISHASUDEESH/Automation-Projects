package basicprogram;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Edgeset_property {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.edge.driver","D:\\EdgeDRiver\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://www.saucedemo.com/");
		

	}

}
