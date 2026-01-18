package Basic;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webdriver_methods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver= new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.facebook.com/");
      driver.manage().window().minimize();
      driver.manage().window().fullscreen();
      
      driver.get("https://www.facebook.com/");
      //get size before maximizing
      Dimension size=driver.manage().window().getSize();
      System.out.println("Size= "+size);
      System.out.println("Height= "+size.getHeight());
      System.out.println("Width= "+size.getWidth());
      
      //maximize
      driver.manage().window().maximize();
       
      //get the size
    System.out.println(driver.manage().window().getSize());
    System.out.println(driver.manage().window().getSize().getHeight());
    System.out.println(driver.manage().window().getSize().getWidth());
    
    //set the size
    driver.manage().window().setSize(new Dimension(250,300));
    
    driver.quit();
      
      
	}

}
