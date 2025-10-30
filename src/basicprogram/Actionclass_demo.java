package basicprogram;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actionclass_demo {

public static void main(String[] args) {
		
//Create Webdriver Instance
		
WebDriver driver=new ChromeDriver();

//Maximize Window

driver.manage().window().maximize();

//Lanuch URL
				
//driver.get("https://demo.guru99.com/test/simple_context_menu.html");

Actions act=new Actions(driver);

//Locate the Right Click Button

/*WebElement rightclickbutton=driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
act.contextClick(rightclickbutton).perform();//code of rightclick action

//MANUAL ! RIGHT CLICK ON BUTTON--->LIST OF ITEMS--------->SHIFT+CTRL+I----------->SHIFT+CTRL+C SELECT AN ITEM
//----IDENTIFY the HTML tag of that ITEM

//Locate the menu item after the right click

driver.findElement(By.xpath("//li[@class='context-menu-item context-menu-icon context-menu-icon-copy']")).click();

//Handling alert

driver.switchTo().alert().accept();		
System.out.println("handled the right click ");


//<---------------Double click Action----------->

//Locate the double click action

WebElement doubleclickbutton=driver.findElement(By.xpath("//button[@ondblclick='myFunction()']"));
act.doubleClick(doubleclickbutton).perform();//code of doubleclick action

//Handling alert

driver.switchTo().alert().accept();		
System.out.println("handled the double click ");*/

//DRAG AND DROP

/*driver.get("https://demoqa.com/droppable");

//Locate the WebElement
WebElement source=driver.findElement(By.id("draggable"));
WebElement target=driver.findElement(By.id("droppable"));
act.dragAndDrop(source, target).perform();
System.out.println("Drag and Dropped");

//text get cheyan

String Textmsg=target.getText();
System.out.println("The message generated after dropping :"+Textmsg);*/

/*driver.get("https://demoqa.com/menu");
//Locate the element

WebElement mainitems2=driver.findElement(By.xpath("//a[text()='Main Item 2']"));
//act.moveToElement(mainitems2).perform();

WebElement submenulist=driver.findElement(By.xpath("//a[text()='SUB SUB LIST »']"));
//act.moveToElement(submenulist).perform();

WebElement submenulist2=driver.findElement(By.xpath("//a[text()='Sub Sub Item 2']"));
//act.moveToElement(submenulist2).click().perform();
System.out.println("handled  mouse hovering");

//chained action

act.moveToElement(mainitems2)
   .pause(1000)
   .moveToElement(submenulist)
   .pause(1000)
   .moveToElement(submenulist2)
   .click()
   .build()
   .perform();

System.out.println("handled  mouse hovering");*/

//simple mouse hovering

driver.get("https://testautomationpractice.blogspot.com/");
WebElement pointme=driver.findElement(By.xpath("//button[@class='dropbtn']"));
act.moveToElement(pointme).perform();
WebElement laptop=driver.findElement(By.xpath("//a[text()='Laptops']"));
act.moveToElement(laptop).click().perform();
System.out.println("handled  mouse hovering");
	}

}
