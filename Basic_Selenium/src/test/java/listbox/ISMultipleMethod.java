package listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ISMultipleMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver =new ChromeDriver();
	     driver.get("https://www.facebook.com/");
	      
	     driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
	     //verify 
	     WebElement dt = driver.findElement(By.id("day"));
	     Select s= new Select(dt);
	     boolean b = s.isMultiple();
	     if(b)
	     {
	    	 System.out.println("Date listbox is multiselectable");
	     }
	     else
	     {
	    	 System.out.println("Date listbox is not multiselectable"); 
	     }
	     driver.close();
	}

	
}
