package ddt;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginFB {

	public static void main(String[] args) throws EncryptedDocumentException, FileNotFoundException, IOException {
		// TODO Auto-generated method stub
		 Workbook book = WorkbookFactory.create( new FileInputStream("C:\\Users\\pavithra\\Desktop\\New Microsoft Excel Worksheet.xlsx"));
		 Sheet sheet = book.getSheet("Sheet2");
		 Row row = sheet.getRow(1);
		 String uname = row.getCell(0).toString();
		 String pwd = row.getCell(1).toString();
		 
		 //login to faceboook
		 WebDriver driver=new ChromeDriver();
		 driver.get("https://www.facebook.com/");
		 driver.findElement(By.id("email")).sendKeys(uname);
		 driver.findElement(By.id("pass")).sendKeys(pwd);
		 driver.findElement(By.name("login"));
		 
		 driver.quit();
	}

}
