package Task;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class OddEvenNumbers {

	@Test
	public void ReadOddEvenFromExcel() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\Gayatri\\Desktop\\Selenium File\\OddEven.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		 Sheet sh = wb.getSheet("Sheet1");
		 
		 int row = sh.getPhysicalNumberOfRows();
		 int column = sh.getRow(0).getPhysicalNumberOfCells();
		 
		 for (int i = 0; i < row; i++)
		 {
	            for (int j = 0; j < column; j++)
	            {

	            	int num = (int) sh.getRow(i).getCell(j).getNumericCellValue();
	            	

	                if (num % 2 == 0) 
	                {
	                    System.out.println(num + " is EVEN");
	                } 
	                else
	                {
	                    System.out.println(num + " is ODD");
	                }
	            }
	            
		 }
	}
}
