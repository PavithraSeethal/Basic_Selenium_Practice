package ddt;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException  {
		// TODO Auto-generated method stub
   //identify the path of excel in project
    String path = "../Basic_Selenium/src/test/resources/New Microsoft Excel Worksheet.xlsx";
    //copy excel file
    FileInputStream file= new FileInputStream(path);
     //to open excel sheet
    Workbook book = WorkbookFactory.create(file);
    //identify the sheet
   Sheet sheet = book.getSheet("Sheet1");
 //identify the row
   Row row = sheet.getRow(0);
 //identify the cell
   Cell cell = row.getCell(0);
   //to read the data Hi123(String)
   String data = cell.getStringCellValue();
   System.out.println(data);
   
   //to read the row 2 data i.e 123(numeric)
   
    
	}

}
