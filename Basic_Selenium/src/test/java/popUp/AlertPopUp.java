package popUp;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertPopUp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts ");
        //Click for JS Alert
        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
        Alert smalert = driver.switchTo().alert();
        Thread.sleep(2000);
        smalert.accept();
        //Click for JS Confirm
        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
        Alert cnmalert = driver.switchTo().alert();
        Thread.sleep(2000);
        cnmalert.accept();
        //Click for JS Prompt
        driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
        Alert pmtalert = driver.switchTo().alert();
        Thread.sleep(2000);
        pmtalert.sendKeys("abcde");
        pmtalert.accept();
        
        driver.close();
        
	}

}
