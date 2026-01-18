package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrangeHrmLogin {
	@FindBy(name="username")
	private WebElement uname;
	
	@FindBy(name="password")
	private WebElement password;
	

	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginButton;
	
	
	public OrangeHrmLogin(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public void enterUsername(String un)
	{
		uname.sendKeys(un);
	}
	public void enterPassword(String pwd)
	{
		password.sendKeys(pwd);
	}
	public void clickOnLoginButton()
	{
		loginButton.click();
	}
	
}
