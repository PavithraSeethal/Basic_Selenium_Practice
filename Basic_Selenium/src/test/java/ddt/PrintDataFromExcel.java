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

public class PrintDataFromExcel {

	public static void main(String[] args) throws EncryptedDocumentException, FileNotFoundException, IOException {
		// TODO Auto-generated method stub
		 Workbook book = WorkbookFactory.create( new FileInputStream("C:\\Users\\pavithra\\Desktop\\New Microsoft Excel Worksheet.xlsx"));
		 Sheet sheet = book.getSheet("Sheet3");
		 int rcount = sheet.getLastRowNum();
		 for(int i=0;i<=rcount;i++)
		 {
			 Row row = sheet.getRow(i);
			short ccount = row.getLastCellNum();
			for(int j=0;j<ccount;j++)
			{
				String cell = row.getCell(j).toString();
				System.out.print(cell+ "\t");
				
				
			}
		System.out.println();
		 }
		 

	}

}
