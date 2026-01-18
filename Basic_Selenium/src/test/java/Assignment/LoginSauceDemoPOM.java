package Assignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginSauceDemoPOM {

private WebElement username;
private WebElement password;
private WebElement loginButton;

public LoginSauceDemoPOM(WebDriver driver)
{
	username=driver.findElement(By.id("user-name"));
	password=driver.findElement(By.id("password"));
	loginButton=driver.findElement(By.id("login-button"));
			
}

public void EnterUsername(String uname)
{
	username.sendKeys(uname);
}
public void EnterPassword(String pwd)
{
	username.sendKeys(pwd);
}
public void ClickOnLoginButton()
{
	loginButton.click();
}

	
}
