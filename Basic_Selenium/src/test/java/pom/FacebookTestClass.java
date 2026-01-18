package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookTestClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    WebDriver driver=new ChromeDriver();
    driver.get("https://www.facebook.com/");
    
    FbLogin fb=new FbLogin(driver);
    fb.enterUsername("abc@gamil.com");
    fb.enterPwd("1234");
    fb.clickOnLoginButton();
    
    driver.close();
	}

}
