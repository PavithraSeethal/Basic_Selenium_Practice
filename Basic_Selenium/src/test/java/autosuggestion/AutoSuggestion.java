package autosuggestion;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestion {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://www.flipkart.com/");
	     
	     driver.findElement(By.name("q")).sendKeys("puma");
	     Thread.sleep(10000);
	     
	    List<WebElement> list = driver.findElements(By.xpath("//ul[@class='_1sFryS _2x2Mmc']/li"));
	    Thread.sleep(10000);
	    int size = list.size();
	    System.out.println(size);
	    driver.close();
	}

}
