package pom;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class GoogleLinkTextFF {

	@FindBy(tagName="a")
	private List<WebElement> allLinks;
	
	public GoogleLinkTextFF(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
    }
public void getLinksText()
{
	for( WebElement links:allLinks)
	{
		String texts = links.getText();
		
		System.out.println(texts);
	}
}
}
