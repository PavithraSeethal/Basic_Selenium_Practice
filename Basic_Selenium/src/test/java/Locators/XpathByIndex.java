package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       WebDriver driver=new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://www.flipkart.com/");
       
       driver.findElement(By.xpath("//input[@name='q']")).sendKeys("redmi mobile");
       driver.findElement(By.xpath("//button[@type='submit']")).click();
       String str = driver.findElement(By.xpath("//div[text()='REDMI A3X (Ocean Green, 64 GB)']/../..//div[contains(text(),'₹5,999')]")).getText();
       System.out.println(str);
       driver.close();
       }

}
