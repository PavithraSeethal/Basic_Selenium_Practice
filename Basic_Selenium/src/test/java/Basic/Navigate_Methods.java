package Basic;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate_Methods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver= new ChromeDriver();
     
     driver.get("https://www.google.com/");
     driver.navigate().to("https://www.facebook.com/");
     
     //back,forward,refresh method
     driver.navigate().back();
     driver.navigate().forward();
     driver.navigate().refresh();
     
     //set the size
     driver.manage().window().setSize(new Dimension(300,600));
     
     //set the position
     driver.manage().window().setPosition(new Point(200,300));
     
     //max, min,fullscreen
     driver.manage().window().maximize();
     driver.manage().window().fullscreen();
     driver.manage().window().minimize();
     
     driver.quit();
     driver.manage().window().maximize();
     
	}

}
