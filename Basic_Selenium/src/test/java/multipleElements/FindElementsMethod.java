package multipleElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindElementsMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     driver.manage().window().maximize();
     driver.get("https://www.google.com/");
     
     List<WebElement> links = driver.findElements(By.tagName("a"));
     System.out.println("Total number of links "+links.size());
     
     //display all likns text using for each loop
//     for(WebElement text:links)
//     {
//    	 System.out.println(text.getText());
//     }
     
     for(int i=0;i<links.size();i++)
     {
    	 WebElement rv = links.get(i);
    	 System.out.println(rv.getText());
     }
     driver.close();
     
	}

}
