package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Basic.Webdriver_methods;

public class XpathINDDependent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver =new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.amazon.in/");
      
      driver.findElement(By.id("twotabsearchtextbox")).sendKeys("one plus13");
      driver.findElement(By.id("nav-search-submit-button")).click();
      String str = driver.findElement(By.xpath("(//span[contains(text(),'OnePlus 13R')]/../../../..//span[@class='a-price-whole'])[1]")).getText();
      System.out.println(str);
      driver.close();
	}

}
