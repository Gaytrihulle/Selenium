package Task;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReverseNumber {

	@Test 
	public void ReadReverseNumberFromExcel() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\Gayatri\\Desktop\\Selenium File\\ReverseNumber.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		 Sheet sh = wb.getSheet("Sheet1");
		 
		 int row = sh.getPhysicalNumberOfRows();
		 int column = sh.getRow(0).getPhysicalNumberOfCells();
		 
		 for (int i = 0; i < row; i++) 
		 {

	            int num = (int) sh.getRow(i).getCell(0).getNumericCellValue();

	            int rev = 0;
	            int temp = num;

	            while (temp != 0) {
	                int digit = temp % 10;
	                rev = rev * 10 + digit;
	                temp = temp / 10;
	            }

	            System.out.println("Original Number : " + num + "  Reversed Number : " + rev);
	            
	        }
	}
}
