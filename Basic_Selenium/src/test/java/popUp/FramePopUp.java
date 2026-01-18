package popUp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramePopUp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriver driver=new ChromeDriver();
        driver.get("https://demo.automationtesting.in/Frames.html");
        
        //index
        //driver.switchTo().frame(0);
        
        //String(id)
        //driver.switchTo().frame("singleframe");
        
        //WE
        WebElement frame = driver.findElement(By.name("SingleFrame"));
        driver.switchTo().frame(frame);
        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("abcd");
        
        driver.quit();
	}

}
