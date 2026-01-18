package testNGParctice;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstExample {
	@Test
	public void TestGoogle() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");

		driver.findElement(By.name("q")).sendKeys("w3schools", Keys.ENTER);
		String Title = driver.getTitle();
		System.out.println(Title);
	}
	@Test
	public void TestFacebook() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		driver.findElement(By.name("email")).sendKeys("w3schools", Keys.ENTER);
		String Title = driver.getTitle();
		System.out.println(Title);
	}
}
