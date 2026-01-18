package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_Id {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver =new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://www.amazon.in/");
     
     By search = By.id("twotabsearchtextbox");
     driver.findElement(search).sendKeys("iphone");
     
     By searchbtn = By.id("nav-search-submit-button");
     driver.findElement(searchbtn).click();
     
     driver.close();
     
	}

}
