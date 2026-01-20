package PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.Pom.Admin;
import com.crm.Pom.Dashboard;
import com.crm.Pom.Login;

public class ExecuteAdmin {

	@Test
	public void admin() throws InterruptedException
	{
		 WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
	       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	       driver.get("https://opensource-demo.orangehrmlive.com/");
	       
	    // Login
	        Login log = new Login(driver);
	        log.username().sendKeys("Admin");
	        log.password().sendKeys("admin123");
	        log.loginButton().click();

	        // Navigate to Admin
	        Dashboard dash = new Dashboard(driver);
	        dash.adminMenu().click();

	        // Admin Page
	        Admin admin = new Admin(driver);
	        //admin.addButton().click();
	        
	        admin.username().sendKeys("Admin");
	        Thread.sleep(3000);
	        
	        // User Role dropdown
	        admin.userRole().click();
	        driver.findElement(By.xpath("//span[text()='Admin']")).click();
	        Thread.sleep(2000);

	        // Employee Name 
	        admin.employeeName().sendKeys("Paul Collings");
	        Thread.sleep(2000);
	        admin.employeeName().sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
	        
	     // Status dropdown
	        admin.statusDropdown().click();
	        driver.findElement(By.xpath("//span[text()='Enabled']")).click();
	        Thread.sleep(2000);
	        
	        admin.searchButton().click();

	        driver.close();
	}
}
