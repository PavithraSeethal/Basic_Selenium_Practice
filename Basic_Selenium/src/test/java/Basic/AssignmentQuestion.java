package Basic;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentQuestion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     
     driver.get("https://www.google.com/");
     driver.get("https://www.facebook.com/");
     driver.navigate().back();

     String title = driver.getTitle();
     if(title.equals("Google"))
     {
    	 System.out.println("Google webpage is displayed");
    	 driver.manage().window().setSize(new Dimension(500,400));
    	 driver.manage().window().setPosition(new Point(250,400));
     }
     else
     {
    	 System.out.println("Google webpage not displayed");
     }
      
     //maximize the window
    	 driver.manage().window().maximize();
    	 driver.navigate().forward();
    	 
    	
		String titlefb = driver.getTitle();
		if(titlefb.contains("Facebook – log in "))
		{
	    	 System.out.println("Facebook webpage is displayed");
	    	
	     }
	     else
	     {
	    	 System.out.println("Facebook webpage not displayed");
	     }
      
		driver.navigate().refresh();
        
		driver.close();
	}
}


