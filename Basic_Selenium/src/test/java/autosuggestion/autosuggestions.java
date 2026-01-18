package autosuggestion;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class autosuggestions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
      WebDriver driver =new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.google.com/");
      
      driver.findElement(By.name("q")).sendKeys("java");
      Thread.sleep(10000);
      //to display autosuggestion count
     List<WebElement> list = driver.findElements(By.xpath("//ul[@class='G43f7e']/li"));
     System.out.println(list.size());
     //to display auto suggestion text
     for(WebElement text:list)
     {
    	System.out.println(text.getText());
     }
     //click any one of the option
     driver.findElement(By.xpath("(//li[@class='sbct PZPZlf'])[1]")).click();
     
     
	}

}
