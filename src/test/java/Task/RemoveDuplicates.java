package Task;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class RemoveDuplicates {

	@Test
	public void removeDuplicatesFromExcel() throws EncryptedDocumentException, IOException
	{
		FileInputStream fis = new FileInputStream("C:\\Users\\Gayatri\\Desktop\\Selenium File\\RemoveDuplicates.xlsx");
		 Workbook wb = WorkbookFactory.create(fis);
		 Sheet sh = wb.getSheet("Sheet1");
		 
		 int row = sh.getPhysicalNumberOfRows();
		 int column = sh.getRow(0).getPhysicalNumberOfCells();
		 
		 for (int i = 0; i < row; i++) {
	            Row row1 = sh.getRow(i);
	            int cols = row1.getPhysicalNumberOfCells();

	            for (int j = 0; j < column; j++) {

	                int num = (int) row1.getCell(j).getNumericCellValue();
	                String input = String.valueOf(num);

	                String result = removeDuplicates(input);

	                System.out.println("Row " + i + " Cell " + j +" Input : " + input +" Output : " + result);
	            }
	        }
	}
	
	public String removeDuplicates(String str) 
	{

        Set<Character> set = new LinkedHashSet<>();

        for (char ch : str.toCharArray()) 
        {
            set.add(ch);
        }

        String output = "";
        for (char ch : set) 
        {
            output += ch;
        }
        return output;
    }
}
