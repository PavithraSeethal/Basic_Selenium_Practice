package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hidden_popUp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
    WebDriver driver=new ChromeDriver();
    driver.get("https://www.abhibus.com/");
    
    driver.findElement(By.id("login-link")).click();
    Thread.sleep(5000);
    driver.findElement(By.id("login-google-link")).click();
    
  //  driver.close();
      
    
    
	}

}
