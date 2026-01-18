package practice;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TstdFbMonthField {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
		 WebElement month = driver.findElement(By.id("month"));
		Select s=new Select(month);
		List<WebElement> options = s.getOptions();
		
		ArrayList arr = new ArrayList();
		
		for(WebElement index:options)
		{
		
			String text = index.getText();
			arr.add(text);		
		}
		
		System.out.println("Months in alphabetic format");
		Collections.sort(arr);
		for(Object months:arr)
		{
			System.out.println(months);
		}
		
		driver.close();

	}

}
