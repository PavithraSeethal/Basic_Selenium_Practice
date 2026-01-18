package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CalenderPopUp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://www.makemytrip.com/");
     Thread.sleep(10000);
     
     driver.findElement(By.xpath("//span[text()='Departure']")).click();
     driver.findElement(By.xpath("//div[text()='June 2025']/../..//p[text()='22']")).click();
	}

}
