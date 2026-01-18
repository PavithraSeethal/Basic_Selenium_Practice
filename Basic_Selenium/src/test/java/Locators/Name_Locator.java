package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Name_Locator {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
    WebDriver driver=new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://www.amazon.in/");
    
    By str=By.id("nav-link-accountList-nav-line-1");
    WebElement ele = driver.findElement(str);
    ele.click();
    
    By str1 = By.id("ab-registration-ingress-link");
    WebElement ele1 = driver.findElement(str1);
    ele1.click();
    
    By str2 = By.id("businessEmail-field-id");
    WebElement ele2 = driver.findElement(str2);
    ele2.sendKeys("abcde@gmail.com");
    
    By str3 = By.id("submit-email");
    WebElement ele3 = driver.findElement(str3);
    ele3.click();
    
    driver.close(); 
	}

}
