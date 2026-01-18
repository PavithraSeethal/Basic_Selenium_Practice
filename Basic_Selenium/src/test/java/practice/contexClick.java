package practice;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class contexClick {

	public static void main(String[] args) throws AWTException {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.get("https://www.amazon.in/");
       
      Actions a =new Actions(driver);
      
     WebElement ele = driver.findElement(By.xpath("//span[text()='Hello, sign in']"));
     a.moveToElement(ele).perform();
     
     driver.findElement(By.xpath("//span[text()='Sign in']")).click();
     
//     a.contextClick().perform();
//      
//     Robot r= new Robot();
//     r.keyPress(KeyEvent.VK_DOWN);
//     r.keyPress(KeyEvent.VK_ENTER);
     
     
      
     
      
     
	}

}
