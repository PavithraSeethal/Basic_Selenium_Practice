package javascript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollUpAndDown {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
	      driver.get("https://www.facebook.com/");
	      
	      JavascriptExecutor js = (JavascriptExecutor) driver;
	      js.executeScript("document.getElementById('email').value='afffsg'");
	      js.executeScript("document.getElementById('pass').value='gvsvs'");
	      
	     WebElement ele = driver.findElement(By.name("login"));
	     
	     js.executeScript("arguments[0].click();",ele);
	     
	     Thread.sleep(2000);
	     js.executeScript("window.scrollTo(0,40)");
	     
	     js.executeScript("window.scrollTo(0,document.body.scrollHeigt);");    
	     Thread.sleep(2000);
	     js.executeScript("window.scrollTo(0,document.body.scrollTop);");
	     Thread.sleep(2000);
}
}
