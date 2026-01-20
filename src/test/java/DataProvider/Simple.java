package DataProvider;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.FileUtility.readFromExcel;

public class Simple {

	@DataProvider(name="login")
	public Object [][] sender() throws EncryptedDocumentException, IOException, InterruptedException
	{
		Object[][] obj = new Object[3][2];      //iteration is based on row size
		
		/*
		obj[0][0] = "Admin";
		obj[0][1] = "admin123";
		obj[1][0] = "Gayu";
		obj[1][1] = "gayu123";
		obj[2][0] = "Raju";
		obj[2][1] = "raju123";
		*/
		
		obj[0][0] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\OrangeHRM.xlsx","Login",0,0);
		obj[0][1] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\OrangeHRM.xlsx","Login",0,1);
		obj[1][0] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\OrangeHRM.xlsx","Login",1,0);
		obj[1][1] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\OrangeHRM.xlsx","Login",1,1);
		obj[2][0] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\OrangeHRM.xlsx","Login",2,0);
		obj[2][1] = readFromExcel.getData("C:\\Users\\Gayatri\\Desktop\\Selenium File\\OrangeHRM.xlsx","Login",2,1);
		
		return obj;
	}
	
	@Test(dataProvider="login")
	public void reciever(String user,String pass) throws InterruptedException          //formal arguments based on column size
	{
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://opensource-demo.orangehrmlive.com/");
		
		driver.findElement(By.name("username")).sendKeys(user);
		driver.findElement(By.name("password")).sendKeys(pass);
		
		Thread.sleep(4000);
		driver.quit();
		
	}
	
}
