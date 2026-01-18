package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderLoginFB {
	

	    @DataProvider(name = "loginData")
	    public Object[][] getData() {
	        return new Object[][] {
	            {"abcde@gmail.com", "12345"},
	            {"fghij@gmail.com", "98765"}
	        };
	    }
	    
	    
	    @Test(dataProvider = "loginData")
	    public void loginToFb(String email, String pwd) {
	        WebDriver driver=new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.facebook.com/");

	        driver.findElement(By.id("email")).sendKeys(email);
	        driver.findElement(By.id("pass")).sendKeys(pwd);
	        driver.findElement(By.name("login")).click();

	       
	        driver.quit();
	    }

}
