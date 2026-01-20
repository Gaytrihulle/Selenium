package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class readFromExcel {

	public static String getData(String path, String sh, int row, int column) throws EncryptedDocumentException, IOException, InterruptedException {
		// TODO Auto-generated method stub
		
		FileInputStream fis = new FileInputStream(path);
		 Workbook wb = WorkbookFactory.create(fis);
		 Sheet sheet =wb.getSheet(sh);
		 Thread.sleep(2000);;
		 
		 String data = sheet.getRow(row).getCell(column).toString();
		  return data;
	}

	
}
