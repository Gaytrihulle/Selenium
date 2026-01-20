package Base;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;


public class BaseClass {

	public WebDriver driver;
	
     @BeforeMethod
	public  void preCondition() throws InterruptedException 
    {

	   String browser = "CHROME";                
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
     
       public void login() 
   {
	    driver.findElement(By.className("ico-login")).click();
	    driver.findElement(By.id("Email")).sendKeys("gaytrihulle@gmail.com");
	    driver.findElement(By.id("Password")).sendKeys("Gayu@1811");
	    driver.findElement(By.cssSelector(".button-1.login-button")).click();
	    
    }
		
      public  void logout()
      {
	        driver.findElement(By.xpath("//a[text()='Log out']")).click();
       }

    @AfterMethod
   public void postCondition()
   {
	   driver.quit();
    }

}
