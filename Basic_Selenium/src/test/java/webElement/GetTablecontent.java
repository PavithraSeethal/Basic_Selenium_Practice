package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetTablecontent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("file:///D:/Selenium%20notes/table.html");
     
   WebElement table = driver.findElement(By.xpath("//table[@border='2']"));
   
    String content = table.getText();
     System.out.println(content);
	}
	
	
}
