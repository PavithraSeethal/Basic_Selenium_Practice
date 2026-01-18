package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDownHandiing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://demoqa.com/select-menu");
     
     JavascriptExecutor js=( JavascriptExecutor)driver;
     js.executeScript("window.scrollTo(0,document.body.scrollTop);");
     
     
     WebElement style = driver.findElement(By.id("oldSelectMenu"));
     Select s=new Select(style);
     s.selectByIndex(4);
     
     
	}

}
