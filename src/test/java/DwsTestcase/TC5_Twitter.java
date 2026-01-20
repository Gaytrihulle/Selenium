package DwsTestcase;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseClass;

public class TC5_Twitter extends BaseClass{

     @Test
	public void TwitterSignup() throws InterruptedException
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
			//web.click();
		    Thread.sleep(2000);
		}
		
		/*
		driver.findElement(By.linkText("Twitter")).click();
		Thread.sleep(2000);
        // Switch to Twitter window
        Set<String> allWindows = driver.getWindowHandles();
        for (String window : allWindows) 
        {
            driver.switchTo().window(window);
            if (driver.getCurrentUrl().contains("twitter")) 
            {
                break;
            }
            
        }
           
            driver.findElement(By.xpath("//span[text()='Create account']")).click();
            Thread.sleep(3000);
            
            driver.findElement(By.xpath("//span[text()='Name']")).sendKeys("raju");
            driver.findElement(By.xpath("//span[text()='Email']")).sendKeys("raju12@gmail.com");
            
            
            
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

         // Click Create Account
         wait.until(ExpectedConditions.elementToBeClickable(
                 By.xpath("//span[text()='Create account']"))).click();

         // Enter Name
         wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Name']"))).sendKeys("raju");

         // Enter email
         wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='Email']"))).sendKeys("raju12@gmail.com");

            driver.switchTo().window(parentWindow);
            
            logout();
          
		
		
	
		Set<String> allWindows = driver.getWindowHandles();

		for (String win : allWindows) {
		    driver.switchTo().window(win);

		    if (driver.getCurrentUrl().contains("twitter")) {

		        System.out.println("Twitter window switched");

		        Thread.sleep(3000);

		        // Click Create Account
		        driver.findElement(By.xpath("//span[text()='Create account']")).click();
		        System.out.println("Create account clicked");

		        Thread.sleep(3000);

		       

		        // Name
		        driver.findElement(By.name("name")).sendKeys("Gaytri Test");

		        // Use email 
		        driver.findElement(By.xpath("//span[text()='Use email instead']")).click();
		        Thread.sleep(2000);

		        // Email
		        driver.findElement(By.name("email")).sendKeys("gaytri_test@gmail.com");

		        // DOB - Month
		        WebElement month = driver.findElement(By.id("SELECTOR_1"));
		        new Select(month).selectByVisibleText("January");

		        // DOB - Day
		        WebElement day = driver.findElement(By.id("SELECTOR_2"));
		        new Select(day).selectByVisibleText("10");

		        // DOB - Year
		        WebElement year = driver.findElement(By.id("SELECTOR_3"));
		        new Select(year).selectByVisibleText("2000");

		        System.out.println("Twitter details entered");

		        break;
		        
		        */
		    }
		
        }
		
	

