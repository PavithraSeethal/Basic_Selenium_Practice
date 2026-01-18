package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nestedfarame {
 public static void main(String agrs[]) throws InterruptedException {
	 WebDriver driver=new ChromeDriver();
	 driver.get("https://the-internet.herokuapp.com/nested_frames");
	 
	 //Left
	 driver.switchTo().frame("frame-top");
     driver.switchTo().frame("frame-left");
	 WebElement ele = driver.findElement(By.tagName("body"));
	 System.out.println(ele.getText());
	 
	 //Middle
	 driver.switchTo().parentFrame();
	 driver.switchTo().frame("frame-middle");
	 WebElement ele1 = driver.findElement(By.id("content"));
	 System.out.println(ele1.getText());
	 
	 
 }
}
