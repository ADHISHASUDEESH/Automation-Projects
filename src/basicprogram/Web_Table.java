package basicprogram;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Web_Table {

public static void main(String[] args) {
	
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();

driver.get("https://www.tutorialspoint.com/selenium/practice/webtables.php");
		
//collect all the data from the rows
		
List<WebElement> rows=driver.findElements(By.xpath("//table[@class='table table-striped mt-3']/tbody/tr"));
		
for(WebElement row:rows)
{
	//collect the cell data
	
	List<WebElement> celldata=row.findElements(By.tagName("td"));
	
	for(WebElement cell:celldata)
	{
		System.out.print(cell.getText()+"  ");
	}
	System.out.println(" ");
}
		
	}

}
