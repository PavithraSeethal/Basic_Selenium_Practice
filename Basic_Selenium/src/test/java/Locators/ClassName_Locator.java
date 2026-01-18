package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassName_Locator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
      WebDriver driver=new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.flipkart.com/");
      
      By search = By.className("Pke_EE");
      WebElement ele = driver.findElement(search);
      ele.sendKeys("mobiles");
      
      Thread.sleep(3000);
      
      By searchbtn = By.className("_2iLD__");
      WebElement ele1 = driver.findElement(searchbtn);
      ele1.click();
      
//      By searchbtn = By.tagName("svg");  
//      WebElement ele1 = driver.findElement(searchbtn);   
//      ele1.click();
      
      driver.close();
 }

}
