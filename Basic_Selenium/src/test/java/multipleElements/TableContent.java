package multipleElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TableContent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    WebDriver driver= new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("file:///D:/Selenium%20notes/table.html");
    
   
  driver.findElement(By.tagName("td"));
  List<WebElement> ele = driver.findElements(By.xpath("//td[3]"));
  int sum=0;
  for(int i=0;i<ele.size()-1;i++)
  {
	  WebElement marks = ele.get(i);
	   String tmrk = marks.getText();
	   int num=Integer.parseInt(tmrk);
	   sum+=num;
	  }
  System.out.println(sum);
 String total = driver.findElement(By.xpath("//tr[7]/td[3]")).getText();
  int totalm=Integer.parseInt(total);
  if(sum==totalm)
  {
	  System.out.println("marks are equal");
	  
  }
  else
  {
	  System.out.println("marks are not equal");
  }
  
  
  
  driver.close();
	}

}
