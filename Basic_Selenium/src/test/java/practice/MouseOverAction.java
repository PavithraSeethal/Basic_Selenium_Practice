package practice;

import java.awt.AWTException;
import java.awt.Robot;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOverAction {

	public static void main(String[] args) throws AWTException {
		// TODO Auto-generated method stub
    WebDriver driver=new ChromeDriver();
    driver.get("https://demoqa.com/menu");
    
    Actions a=new Actions(driver);
   WebElement ele = driver.findElement(By.linkText("Main Item 2"));
   a.moveToElement(ele).perform();
   
   driver.findElement(By.linkText("Sub Item")).click();
	}

}
