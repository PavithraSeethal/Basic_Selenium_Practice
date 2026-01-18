package testNGParctice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import java.time.Duration;

public class OrangeHRM {
    WebDriver driver;
    WebDriverWait wait;

    @Test
    public void launchApp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test(dependsOnMethods = "launchApp")
    public void enterLoginDetails() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username"))).sendKeys("Admin");
        driver.findElement(By.name("password")).sendKeys("admin123");
        driver.findElement(By.xpath("//button[@type='submit']")).click();
    }

    @Test(dependsOnMethods = "enterLoginDetails")
    public void navigateToMyInfo() {
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("My Info"))).click();
    }

    @Test(dependsOnMethods = "navigateToMyInfo")
    public void verifyMyInfo() {
        WebElement myInfoSection = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.className("orangehrm-edit-employee-content"))
        );
        System.out.println("My Info page displayed: " + myInfoSection.isDisplayed());
        driver.quit();
    }
}
