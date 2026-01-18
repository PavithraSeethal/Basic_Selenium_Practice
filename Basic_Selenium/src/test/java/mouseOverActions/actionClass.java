package mouseOverActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://www.irctc.co.in/nget/train-search");
	     
	     Actions a = new Actions(driver);
	     
	     WebElement ele = driver.findElement(By.xpath("//a[text()=' MORE ']"));
	     a.moveToElement(ele).perform();
	     driver.findElement(By.xpath("//span[text()='Link Your Aadhaar']")).click();
	     
	     driver.close();
	}

}
