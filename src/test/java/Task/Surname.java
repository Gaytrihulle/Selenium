package Task;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class Surname {

	@Test
	public void printSurnameFromExcel() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\Gayatri\\Desktop\\Selenium File\\Surname.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		 Sheet sh = wb.getSheet("Sheet1");
		 
		 int row = sh.getPhysicalNumberOfRows();
		 int column = sh.getRow(0).getPhysicalNumberOfCells();
		 

	        for (int i = 0; i < row; i++) {
	            Row row1 = sh.getRow(i);
	           // int cols = row.getPhysicalNumberOfCells();

	            for (int j = 0; j < column; j++) {

	                String fullName = row1.getCell(j).getStringCellValue();

	                // Inbuilt method logic
	                String[] parts = fullName.split(" ");
	                String surname = parts[parts.length - 1];

	                System.out.println(" Surname : " + surname);
	            }
	        }
	}
}
