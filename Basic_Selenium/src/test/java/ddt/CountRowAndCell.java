package ddt;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class CountRowAndCell {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// TODO Auto-generated method stub
		String path = "C:\\Users\\pavithra\\Desktop\\New Microsoft Excel Worksheet.xlsx";
	    FileInputStream file= new FileInputStream(path);
	    
	    Workbook book = WorkbookFactory.create(file);
	   
	   Sheet sheet = book.getSheet("Sheet1");
	   
	   int rowCount = sheet.getLastRowNum();
	    
	   for(int i=0;i<=rowCount;i++)
		   
	   {
		   int cell = 0;
		   Row row = sheet.getRow(i);
		   //cell = row.getLastCellNum();	
		   System.out.println("row="+i+"cell="+ cell);
	   }
	   
	   
	}

}
