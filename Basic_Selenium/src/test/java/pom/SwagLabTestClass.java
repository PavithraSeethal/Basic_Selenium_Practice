package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwagLabTestClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver= new ChromeDriver();
     driver.get("https://www.saucedemo.com/v1/");
     
     SwaglabLogin s=new  SwaglabLogin(driver);
     s.enterUsername("standard_user");
     s.enterPassword("secret_sauce");
     s.clickOnLoginButton();
     
     driver.close();
    		 
	}

}
