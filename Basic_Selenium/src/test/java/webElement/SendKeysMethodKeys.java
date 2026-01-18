package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SendKeysMethodKeys {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
	      driver.manage().window().maximize();
	      driver.get("https://www.facebook.com/");
	      
	     driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).sendKeys(Keys.ENTER);
	     Thread.sleep(3000);
	     WebElement str = driver.findElement(By.name("firstname"));
	     
	     str.sendKeys("admin");
	     str.sendKeys(Keys.CONTROL+"A");
	     str.sendKeys(Keys.BACK_SPACE);
	      }

}
