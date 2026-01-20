package com.crm.BaseClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class DwsBase {

	public static WebDriver driver = null;
	public static String browser = "chrome";
	
	@BeforeClass
	public void preCondition()
	{
		                 
		    if(browser.equalsIgnoreCase("chrome"))
		   {
			  driver = new ChromeDriver();
		   }
		   else if(browser.equalsIgnoreCase("firefox"))
		   {
			 driver = new FirefoxDriver();
			   
		    }
		    else if(browser.equalsIgnoreCase("edge"))
		   {
			  driver = new EdgeDriver();
		    }
		    else
		    {
			     driver = new ChromeDriver();
		    }
		
		       driver.manage().window().maximize();
		       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		       driver.get("https://demowebshop.tricentis.com/");
		}
	
	   @BeforeMethod 
	   public void login()
	   {
		   driver.findElement(By.className("ico-login")).click();
		    driver.findElement(By.id("Email")).sendKeys("gaytrihulle@gmail.com");
		    driver.findElement(By.id("Password")).sendKeys("Gayu@1811");
		    driver.findElement(By.cssSelector(".button-1.login-button")).click();
		    System.out.println("Login is successfull");
	   }
	   
	   @AfterMethod
	   public void logout()
	   {
		   driver.findElement(By.xpath("//a[text()='Log out']")).click();
		   System.out.println("logout is successfull");
	   }
	   
	   @AfterClass
	   public void postCondition() throws InterruptedException
	   {
		   Thread.sleep(2000);
		   driver.quit();
	   }
}
