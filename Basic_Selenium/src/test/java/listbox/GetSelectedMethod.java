package listbox;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetSelectedMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://www.facebook.com/");
	     
	     driver.findElement(By.xpath("//a[@class='_42ft _4jy0 _6lti _4jy6 _4jy2 selected _51sy']")).click();
	     //select option
	     WebElement ele = driver.findElement(By.id("month"));
	     Select s=new Select(ele);
	     s.selectByVisibleText("May");
	     //to display single selected option
	     WebElement selectedOption = s.getFirstSelectedOption();
	     System.out.println(selectedOption.getText());
	     
	     driver.close();
	     
	}

}
