package practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ToDisplayMonthOfFB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver=new ChromeDriver();
		    driver.get("https://www.facebook.com/");
		    
		    driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		    
		    WebElement month = driver.findElement(By.id("month"));
		    Select s=new Select(month);
		   List<WebElement> options = s.getOptions();
		   
		   List<String> monthsAlpha = new ArrayList();
		   for(int i=0;i<options.size();i++)
		   {
			   WebElement index = options.get(i);
			   String text = index.getText();
			   monthsAlpha.add(text);
			   
		   }
		   
		   
		   Collections.sort(monthsAlpha);
		  
		   System.out.println("Months in alphabetical order");
		   for(String months:monthsAlpha)
		   {
			   System.out.println(months);
		   }
	       driver.close();
		    
	}

}
