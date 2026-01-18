package mouseOverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyUpAndKeyDownMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver=new ChromeDriver();
	     driver.get("https://www.facebook.com/");
	     Actions a =new Actions(driver);
	     
	     driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
	     
	    WebElement fname = driver.findElement(By.name("firstname"));
	    a.keyDown(Keys.SHIFT).perform();
	    a.sendKeys(fname,"p");
	    a.keyUp(Keys.SHIFT).perform();
	    a.sendKeys(fname,"a").perform();
	    a.keyDown(Keys.SHIFT).perform();
	    a.sendKeys(fname,"v").perform();
	    a.keyUp(Keys.SHIFT).perform();
	    a.sendKeys(fname,"i").perform();
	    a.keyDown(Keys.SHIFT).perform();
	    a.sendKeys(fname,"t").perform();
	    a.keyUp(Keys.SHIFT).perform();
	    a.sendKeys(fname,"h").perform();
	    a.keyDown(Keys.SHIFT).perform();
	    a.sendKeys(fname,"r").perform();
	    a.keyUp(Keys.SHIFT).perform();
	    a.sendKeys(fname,"a").perform();
	    
	}

}
