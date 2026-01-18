package practice;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingAlertPopUpwithScrollDown {

	public static void main(String[] args) throws InterruptedException {
   WebDriver driver=new ChromeDriver();
   driver.manage().window().maximize();
   driver.get("https://demoqa.com/alerts");
  
   JavascriptExecutor js=(JavascriptExecutor)driver;
   js.executeScript("window.scrollTo(0,500);");
  
  driver.findElement(By.id("alertButton")).click();
  Alert alert = driver.switchTo().alert();
  alert.accept();
  
 driver.findElement(By.id("timerAlertButton")).click();
 Thread.sleep(6000);
 Alert alert1 = driver.switchTo().alert();
 alert1.accept();
 
 driver.findElement(By.id("confirmButton")).click();
 Alert alert2 = driver.switchTo().alert();
 alert2.accept();
 
 driver.findElement(By.id("promtButton")).click();
 Alert alert3 = driver.switchTo().alert();
 alert3.sendKeys("Pavithra");
 alert3.accept();
   
    

    driver.close();
	}

}
