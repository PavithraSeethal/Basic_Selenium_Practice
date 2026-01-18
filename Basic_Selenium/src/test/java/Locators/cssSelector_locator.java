package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class cssSelector_locator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.amazon.in/");
       
      driver.findElement(By.cssSelector("span[id='nav-link-accountList-nav-line-1']")).click();
      driver.findElement(By.cssSelector("a[id='ab-registration-ingress-link']")).click();
      WebElement str = driver.findElement(By.cssSelector("input[id='businessEmail-field-id']"));
      str.sendKeys("abce@gmail.com");
      driver.findElement(By.cssSelector("button[type='submit']")).click();
      
	}

}
