package ddt;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToAddCellValue {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
	    Workbook book = WorkbookFactory.create( new FileInputStream("C:\\Users\\pavithra\\Desktop\\New Microsoft Excel Worksheet.xlsx"));
	    Sheet sheet = book.getSheet("Sheet1");
	    Cell cell = sheet.createRow(5).createCell(3);
	    cell.setCellValue("Selenium");
	    FileOutputStream out=new  FileOutputStream("C:\\Users\\pavithra\\Desktop\\New Microsoft Excel Worksheet.xlsx");
	    book.write(out);
	}

}
