package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class IsSelectedMethod {

	private static Object elseif;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver= new ChromeDriver();
      driver.get("https://www.facebook.com/");
      
      driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
      WebElement female = driver.findElement(By.xpath("//input[@value='1']"));
      female.click();
      boolean s1 = female.isSelected();
      if(s1)
      {
    	  System.out.println("female radio button is selected");
      }
      else
      {
    	  System.out.println("female radio button is not selected");
      }
      
      WebElement male = driver.findElement(By.xpath("//input[@value='2']"));
      male.click();
      boolean s2 = male.isSelected();
      if(s2)
      {
    	  System.out.println("male radio button is selected");
      }
      else if(s1)
      {
    	  
    	  System.out.println("female radio button is not selected");
      }
      
      boolean s3 = female.isSelected();
      if(s3)
      {
    	  System.out.println("female radio button is selected");
      }
      else
      {
    	  System.out.println("female radio button is not selected");
      }
      
      driver.close();
	}

}
