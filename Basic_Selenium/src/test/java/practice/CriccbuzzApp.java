package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CriccbuzzApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    WebDriver driver =new ChromeDriver();
    driver.get("https://www.cricbuzz.com/");
    
  driver.findElement(By.xpath("//div[contains(text(),'Day 2: Stumps - Australia ')]")).click();
  driver.findElement(By.linkText("Scorecard")).click();
    
  List<WebElement> rows = driver.findElements(
          By.xpath("//div[@class='cb-col cb-col-100 cb-ltst-wgt-hdr']//div[@class='cb-col cb-col-100 cb-scrd-itms ']")
      );


      for (int i = 0; i < rows.size(); i++) {
          WebElement row = rows.get(i);
          
          List<WebElement> columns = row.findElements(By.tagName("div"));

              String name = columns.get(0).getText(); 
              String runs = columns.get(2).getText(); 

            
               System.out.println(name + " - " + runs);
           
          
      }

    
      driver.quit();
    
	}
}
