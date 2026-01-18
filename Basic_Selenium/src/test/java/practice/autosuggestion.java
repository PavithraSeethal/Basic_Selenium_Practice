package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestion {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
    WebDriver driver =new ChromeDriver();
		   driver.get("https://www.amazon.in/");
   
   driver.findElement(By.id("twotabsearchtextbox")).sendKeys("mobile");
   Thread.sleep(5000);
   List<WebElement> options = driver.findElements(By.xpath("//div[@class='left-pane-results-container']/div"));
   Thread.sleep(5000);
   int count = options.size();
   System.out.println("count="+count);
   
   for(int i=0;i<count;i++)
   {
	  WebElement index = options.get(i);
	  String text = index.getText();
	  System.out.println(text);
   }
   
  
   
	}

}
