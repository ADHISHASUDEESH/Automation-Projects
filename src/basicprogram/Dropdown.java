package basicprogram;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

public static void main(String[] args) {
	
	//create webdriver instance
	
WebDriver driver=new ChromeDriver();

//maximize window

driver.manage().window().maximize();

//lanuch url
		
		driver.get("https://letcode.in/dropdowns");
		
		//-----------single select drop down------
		
		//locate dropdown
		
		WebElement fruits=driver.findElement(By.id("fruits"));
		
		//create an instance of select element
		
		Select fruitdropdown=new Select(fruits);
		
		//1.select an item using index
		
		fruitdropdown.selectByIndex(1);
		System.out.println("The selected item is :"+fruitdropdown.getFirstSelectedOption().getText());
		
		//2.select an item using value
		
		fruitdropdown.selectByValue("3");
		System.out.println("The selected item is :"+fruitdropdown.getFirstSelectedOption().getText());
		
		//3.select an item using visible text
		
		fruitdropdown.selectByVisibleText("Orange");
		System.out.println("The selected item is :"+fruitdropdown.getFirstSelectedOption().getText());
		
		//4.Display all items in the drop down
		
		List<WebElement>items=fruitdropdown.getOptions();
		System.out.println("The items in the list are");
		
		for(WebElement item:items)
		{
			System.out.println(item.getText());
		}
		//find the size of the list
		
		int listsize=items.size();
		System.out.println("The size of the list is "+listsize);
				
		//----------------Multi Select options------------
		
		//Locate the multiselect dropdown
		
		WebElement superheros=driver.findElement(By.id("superheros"));
		
		//create an instance of select element
		
		Select herodropdown=new Select(superheros);
		
		//check whether the drop down is multiselect or not
		
		if(herodropdown.isMultiple())
		{
			
		System.out.println("Multi select is possible");	
		
		//select multiple items
		
		//1.select by value
		
		herodropdown.selectByValue("cm");
		//herodropdown.deselectByValue("cm");
		
		//2.select by index
		
		herodropdown.selectByIndex(0);
		//herodropdown.deselectByIndex(0);

		//3.select by visibletext
		
		herodropdown.selectByVisibleText("Captain Marvel");
		//herodropdown.deselectByVisibleText("Captain Marvel");
		//4.display all selected items
		herodropdown.deselectAll();
		List<WebElement>selectedhero=herodropdown.getAllSelectedOptions();
		System.out.println("The selected item are");
		for(WebElement heros:selectedhero)
		{
			System.out.println(heros.getText());
			
		}
		
		}	
				
	}

}
