package multipleElements;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class getAttribute {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriver driver=new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://www.flipkart.com/");
	     
	 
	     List<WebElement> img = driver.findElements(By.tagName("img"));
	    Object rv;
		for( WebElement rv1:img)
	    {
	    	//to display src attribute value
			String src = rv1.getAttribute("src");
	    	System.out.println(src);
	    }
	
	     driver.close();
	}

}
