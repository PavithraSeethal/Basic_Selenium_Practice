package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateFBAccount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    WebDriver driver=new ChromeDriver();
    driver.get("https://www.facebook.com/");
    
    driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
    driver.findElement(By.name("firstname")).sendKeys("ABCDE");
    driver.findElement(By.name("lastname")).sendKeys("hj");
    
    WebElement date = driver.findElement(By.id("day"));
	Select d=new Select(date);
	d.selectByIndex(16);
	
	WebElement month = driver.findElement(By.id("month"));
	Select m=new Select(month);
	m.selectByValue("6");
	
	WebElement year = driver.findElement(By.id("year"));
	Select y=new Select(year);
	y.selectByVisibleText("1994");
	
	driver.findElement(By.xpath("//input[@value='1']")).click();
	
	driver.findElement(By.name("reg_email__")).sendKeys("9876545678");
	
	driver.findElement(By.name("reg_passwd__")).sendKeys("rtyuiokj");
	

	driver.findElement(By.name("websubmit")).click();
	
	}

}
