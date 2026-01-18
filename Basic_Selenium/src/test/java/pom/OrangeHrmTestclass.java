package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class OrangeHrmTestclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
	     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	    
	     Thread.sleep(3000);
	     OrangeHrmLogin o=new  OrangeHrmLogin(driver);
	     o.enterUsername("Admin");
	     o.enterPassword("admin123");
	     o.clickOnLoginButton();
	     
	     driver.close();
	    		 
	}

}
