package practice;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ProKabbaddiApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver =new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://www.prokabaddi.com/standings");
	     
	     // Get all rows from the points table
	        List<WebElement> rows = driver.findElements(By.xpath("//div[@class='table-data']/div"));

	        for (WebElement row : rows) {
	            // Check if the row contains Haryana Steelers
	            if (row.getText().contains("Haryana Steelers")) {
	                // Get all columns inside that row
	                List<WebElement> columns = row.findElements(By.xpath("//div"));

	              
	                String teamName = columns.get(0).getText();
	                String played = columns.get(1).getText(); 
	                String won = columns.get(2).getText();  
	                String lost = columns.get(3).getText();   
	                
	                String points = columns.get(9).getText(); 

	                System.out.println("Team: " + teamName);
	                System.out.println("P: " + played);
	                System.out.println("W: " + won);
	                System.out.println("L: " + lost);
	                System.out.println("Points: " + points);
	                break; 
           
	}

}
	}}
