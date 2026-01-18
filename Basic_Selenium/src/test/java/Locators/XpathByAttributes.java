package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByAttributes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://www.amazon.in/");
	       Thread.sleep(3000);
	       driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']']")).sendKeys("Puma");
	       
	       driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
	        
	       driver.close();
	}

}
