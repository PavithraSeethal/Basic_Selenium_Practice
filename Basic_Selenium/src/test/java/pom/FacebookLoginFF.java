package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FacebookLoginFF {

		
    @FindBy(id="email")
    private WebElement uname;
    @FindBy(id="pass")
    private WebElement pwd;
    @FindBy(name="login")
    private WebElement loginButton;
    
    public FacebookLoginFF(WebDriver driver)
    {
    	PageFactory.initElements(driver,this);
    }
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
    
	

