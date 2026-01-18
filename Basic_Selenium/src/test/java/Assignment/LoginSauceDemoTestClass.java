package Assignment;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;



public class LoginSauceDemoTestClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      WebDriver driver =new ChromeDriver();
      driver.manage().window().maximize();
      driver.get("https://www.saucedemo.com/v1/");
      
      LoginSauceDemoPOM s= new LoginSauceDemoPOM(driver);
      s.EnterUsername("standard_user");
      s.EnterPassword("secret_sauce");
      s.ClickOnLoginButton();
      
      driver.close();
    		
	}

}
