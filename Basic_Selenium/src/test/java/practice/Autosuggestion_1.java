package practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class Autosuggestion_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver =new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://www.amazon.in/");
     
     driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Nike");
     //To click on 2nd option
     driver.findElement(By.id("sac-suggestion-row-2")).click();
   
     driver.close();
     }
     
}
