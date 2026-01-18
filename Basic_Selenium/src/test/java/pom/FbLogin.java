package pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class FbLogin {
	//variable declaration
 private WebElement uname;
 private WebElement pwd;
 private WebElement loginButton;
 
 //variable initialization
 public FbLogin(WebDriver driver)
 {
	 uname=driver.findElement(By.id("email"));
	 pwd=driver.findElement(By.id("pass"));
	 loginButton=driver.findElement(By.name("login"));
 }
 
 //variable utilization
 public void enterUsername(String name)
 {
	 uname.sendKeys(name);
 }
 public void enterPwd(String pword)
 {
	 pwd.sendKeys(pword);
 }
 public void clickOnLoginButton()
 {
	 loginButton.click();
 }
}
