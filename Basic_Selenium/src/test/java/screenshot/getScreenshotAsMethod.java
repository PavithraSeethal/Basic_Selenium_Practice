package screenshot;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class getScreenshotAsMethod {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
     WebDriver driver=new ChromeDriver();
     driver.get("https://www.google.com/");
     
     TakesScreenshot ts= (TakesScreenshot) driver;
     File screen = ts.getScreenshotAs(OutputType.FILE);
     
    File dest = new File("ScreenShot/GooglePage.png");
    
    FileUtils.copyFile(screen, dest);
	}

}
