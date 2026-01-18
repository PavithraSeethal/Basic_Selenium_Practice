package webElement;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetSizeMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://www.facebook.com/");
	    
	    Dimension email = driver.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy']")).getSize();
	    System.out.println("email length="+email);
	    Dimension pwd = driver.findElement(By.xpath("//input[@class='inputtext _55r1 _6luy _9npi']")).getSize();
	    System.out.println("password length="+pwd);
	    
	    if(email.equals(pwd))
	    {
	    	System.out.println("length is equal");
	    }
	    else 
	    {
	    	System.out.println("length is not equal");
	    }
	}

}
