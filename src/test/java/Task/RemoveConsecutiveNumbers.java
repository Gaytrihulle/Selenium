package Task;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.FileUtility.readFromExcel;

public class RemoveConsecutiveNumbers {

	@DataProvider(name = "Consecutive")
	public Object[][] removeConsecutiveNumbersFromExcel() throws EncryptedDocumentException, IOException, InterruptedException
	{
        Object[][]obj = new Object[3][2];
        
        obj[0][0] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\Consecutive.xlsx","Consecutive", 0, 0);
        obj[0][1] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\Consecutive.xlsx","Consecutive", 0, 1);
        obj[1][0] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\Consecutive.xlsx","Consecutive", 1, 0);
        obj[1][1] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\Consecutive.xlsx","Consecutive", 1, 1);
        obj[2][0] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\Consecutive.xlsx","Consecutive", 2, 0);
        obj[2][1] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\Consecutive.xlsx","Consecutive", 2, 1);
        
        
		return obj; 	 
	}
	
	@Test(dataProvider = "Consecutive")
	public void removeDuplicatesTest(String input1, String input2) 
	{
     
		 String Input1 = input1.replace(".0", "");
		    String Input2 = input2.replace(".0", "");
		
	    System.out.println("Input 1 : " + Input1 + " Output : " + removeDuplicates(Input1));
	    System.out.println("Input 2 : " + Input2 + "  Output : " + removeDuplicates(Input2));
	}

	public String removeDuplicates(String str) {

	    String output = "";

	    for (int i = 0; i < str.length(); i++) 
	    {
	        if (output.indexOf(str.charAt(i)) == -1) 
	        {
	            output += str.charAt(i);
	        }
	    }
	    
	    return output;
	}

}
