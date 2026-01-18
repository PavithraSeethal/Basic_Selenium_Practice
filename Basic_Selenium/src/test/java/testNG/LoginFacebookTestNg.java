package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginFacebookTestNg
{

	@Test
	public void login()
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.findElement(By.id("email")).sendKeys("abc@gamil.com");
		driver.findElement(By.id("pass")).sendKeys("13232");
		driver.findElement(By.name("login")).click();
	}		
}
