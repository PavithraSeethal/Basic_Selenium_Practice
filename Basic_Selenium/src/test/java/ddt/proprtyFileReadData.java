package ddt;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class proprtyFileReadData {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		//copy file from ROM to RAM
    FileInputStream file= new FileInputStream("./src/test/resources/data.properties");
    //open property file
     Properties data= new Properties();
     data.load(file);
     //fetch data
     String email = data.getProperty("email");
     String pwd = data.getProperty("password");
     
     WebDriver driver=new ChromeDriver();
     driver.get("https://www.facebook.com/");
     driver.findElement(By.id("email")).sendKeys(email);
     driver.findElement(By.id("pass")).sendKeys(pwd);
     
     
    		
	}

}
