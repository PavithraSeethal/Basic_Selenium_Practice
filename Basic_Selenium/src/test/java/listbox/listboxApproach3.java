package listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class listboxApproach3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver =new ChromeDriver();
      driver.get("https://www.facebook.com/");
      
      driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
      
      WebElement date = driver.findElement(By.id("day"));
      Select s=new Select(date);
      s.selectByIndex(5);
      
      WebElement month = driver.findElement(By.id("month"));
      Select s1=new Select(month);
      s1.selectByValue("10");
      
      WebElement year = driver.findElement(By.id("year"));
      Select s2=new Select(year);
      s2.selectByVisibleText("2010");
      
      driver.close();
      
      
      
	}

}
