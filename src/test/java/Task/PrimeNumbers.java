package Task;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class PrimeNumbers {

	@Test
	public void ReadprimeNumberFromExcel() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\Gayatri\\Desktop\\Selenium File\\PrimeNumbers.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		 Sheet sh = wb.getSheet("Sheet1");
		 
		 int row = sh.getPhysicalNumberOfRows();
		 int column = sh.getRow(0).getPhysicalNumberOfCells();
		 
		// String[][] str = new String[row][column];
	//	 System.out.println(row+"====="+column);
		 
		 for (int i = 0; i < row; i++)
		 {
	            for (int j = 0; j < column; j++)
	            {

	            	int num = (int) sh.getRow(i).getCell(j).getNumericCellValue();

	                if (isPrime(num)) 
	                {
	                    System.out.println(num + " is Prime");
	                }
	            }
	        }		 
	}
	
	@Test
	public boolean isPrime(int num) 
	 {
	        if (num <= 1)
	            return false;

	        for (int i = 2; i <= num / 2; i++) 
	        {
	            if (num % i == 0)
	                return false;
	        }
	        
	        return true;
	    }
}
