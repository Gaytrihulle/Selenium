package DwsTestcase;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseClass;

public class TC2_FacebookSignup extends BaseClass{

	@Test
	public void FacebookSignup() throws InterruptedException
	{
		      //Verify the page by using url 
		     String expectedUrl = "https://demowebshop.tricentis.com/";
		     String actualUrl = driver.getCurrentUrl();

		    if (actualUrl.equals(expectedUrl)) 
		    {
		         System.out.println("Page verified successfully");
		    } 
		   else 
		    {
		         System.out.println("Page verification failed");
		    }
				 
				login();
				
				//Scroll Down and  Click facebook,rss,youtube,google,twitter which is present at the bottom of the page by using findelements 
				String parentWindow = driver.getWindowHandle();
				
				
				Actions act = new Actions(driver);
				act.keyDown(Keys.PAGE_DOWN).perform();
				Thread.sleep(2000);
				
				List<WebElement> links = driver.findElements(By.xpath("//div[@class='column follow-us']//a"));
				for (WebElement web : links)
				{
					act.keyDown(Keys.CONTROL).click(web).perform();
				    Thread.sleep(1000);
				}
				
				Thread.sleep(1000);
				
			
				//click on facebbok
				driver.findElement(By.xpath("//a[text()='Facebook']")).click();
				Thread.sleep(2000);
				
				Set<String> childs = driver.getWindowHandles();
				//System.out.println("childs");
				Thread.sleep(2000);
				
				for (String str : childs) 
				{
					driver.switchTo().window(str);
					//Thread.sleep(2000);
					if (driver.getTitle().contains("Facebook")) 
					{
		                break;
					}   
				}
				
				
				//Click create new Account button in facebook
				driver.findElement(By.xpath("//span[text()='Create new account']")).click();
				Thread.sleep(5000);
				
				Set<String> signUpWindow = driver.getWindowHandles();
				for (String str : signUpWindow) 
				{
					if(!str.equals(parentWindow))
					{
						driver.switchTo().window(str);
					}
				}
				
				Thread.sleep(2000);
				
				/*
				 //fill first name
		 		 driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Gaytri");
				//WebElement name = driver.findElement(By.name("firstname"));
				//name.clear();
				//name.sendKeys("gaytri");
		 		Thread.sleep(1000);
		 		*/
				
				WebElement firstName = driver.findElement(By.name("firstname"));
				firstName.click();
				firstName.clear();
				firstName.sendKeys("Gaytri");
		 		
				/*
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

				WebElement createAccount = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//span[text()='Create new account']")));

					JavascriptExecutor js = (JavascriptExecutor) driver;
					js.executeScript("arguments[0].click();", createAccount);
					
					wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//form")));
					//System.out.println(driver.findElements(By.name("firstname")).size());

					
					wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='firstname']"))).sendKeys("kaju");
				
					*/

		 		 //fill last name
		 		 driver.findElement(By.name("lastname")).sendKeys("Hulle");
		 		 Thread.sleep(1000);
		 		
		 		 //fill birthday date
		 		driver.findElement(By.name("birthday_day")).sendKeys("18");
				 Thread.sleep(1000);
				 
				 driver.findElement(By.name("birthday_month")).sendKeys("Nov");
				 Thread.sleep(1000);
				 
				 driver.findElement(By.name("birthday_year")).sendKeys("2001");
				 Thread.sleep(1000);
				 
				 driver.findElement(By.name("sex")).click();
				 Thread.sleep(1000);
				 
				 driver.findElement(By.name("reg_email__")).sendKeys("gayuhulle@gmail.com");
				 //Thread.sleep(1000);
				 
				 driver.findElement(By.name("reg_passwd__")).sendKeys("654321");
				 Thread.sleep(1000);
				 
				 driver.switchTo().window(parentWindow);
				 
				 
				 
				 
	}
}
