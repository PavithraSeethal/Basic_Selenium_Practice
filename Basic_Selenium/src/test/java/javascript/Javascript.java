package javascript;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Javascript {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver=new ChromeDriver();
      driver.get("https://www.facebook.com/");
      
     JavascriptExecutor js = (JavascriptExecutor) driver;
     js.executeScript("document.getElementById('email').value='amin'");
     js.executeScript("document.getElementById('pass').value='123123'");
     
    WebElement ele = driver.findElement(By.name("login"));
    js.executeScript("arguments[0].click();", ele);
    
//    js.executeScript("arguments[0].click(); arguments[1].style.background='red';", ele1, ele2);
//    arguments[0] refers to ele1
//
//    arguments[1] refers to ele2
	}

}
