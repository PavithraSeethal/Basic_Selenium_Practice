package testNGParctice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertion {
	@Test

	public void TestFacebook() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");

		driver.findElement(By.name("email")).sendKeys("w3schools", Keys.ENTER);

		SoftAssert s = new SoftAssert();
		// Title assertion
		String actualTitle = driver.getTitle();
		String excpectedtitle = "Log in to Facebookkkk";//soft assert throw exception here, but rest of the code is executed
		s.assertEquals(actualTitle, excpectedtitle, "Title is mismatched");

		// URL assertion
		String actualURL = driver.getCurrentUrl();
		String excpectedURL = "https://www.facebook.com/";
		s.assertEquals(actualURL, excpectedURL, "URL is mismatched");

		// Text Assertion
		String actualText = driver.findElement(By.name("email")).getAttribute("value");
		String excpectedText = "";
		s.assertEquals(actualText, excpectedText, "Text is mismatched");

		// Border Assertion
		String actualBorder = driver.findElement(By.name("email")).getCssValue("border");
		String excpectedBorder = "1px solid rgb(240, 40, 73)";
		s.assertEquals(actualBorder, excpectedBorder, "Border is mismatched");

		// Error message
		String actualErrorMsg = driver.findElement(By.xpath("//div[@id='email_container']//div[2]")).getText();
		String excpectedErrorMsg = "The email address or mobile number you entered isn't connected to an account. Find your account and log in";
		s.assertEquals(actualErrorMsg, excpectedErrorMsg, "Error message  is mismatched");

		driver.quit();
		s.assertAll();

	}
}
