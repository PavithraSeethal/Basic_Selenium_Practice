package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathIndependentandDepedent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	       WebDriver driver=new ChromeDriver();
	       driver.manage().window().maximize();
	       driver.get("https://www.flipkart.com/");
	       
	       driver.findElement(By.xpath("//input[@name='q']")).sendKeys("redmi 9 activ(coral green,128gb)");
	       driver.findElement(By.xpath("//button[@type='submit']")).click();
	       String str = driver.findElement(By.xpath("(//div[@class='KzDlHZ']/..//span[@class='Wphh3N'])[1]")).getText();
	       System.out.println(str);
	       driver.close();
	       
	       
	}

}
