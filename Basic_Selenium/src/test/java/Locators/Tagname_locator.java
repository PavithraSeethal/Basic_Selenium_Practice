package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tagname_locator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
      WebDriver driver=new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.facebook.com/");
      
    
      //email TF
      By tn = By.id("email");
      WebElement un = driver.findElement(tn);
      un.sendKeys("abcde@gmail.com");
      
      //password TF
      By tname = By.id("pass");
      WebElement pw = driver.findElement(tname);
      pw.sendKeys("123456");
      
      driver.close();
      
      
      }

}
