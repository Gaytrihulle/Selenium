package DwsTestcase;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Base.BaseClass;

public class TC4_DigitalDownloadsDropDownMenu extends BaseClass {

	@Test
	public void DigitalDownloadDropDown() throws InterruptedException 
	{
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 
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
				
				//Click digital download link 
				driver.findElement(By.linkText("Digital downloads")).click();
				
				//sort by dropdown
				WebElement Sort_by = driver.findElement(By.id("products-orderby"));
				Select selSort = new Select(Sort_by);
				
				List<WebElement> values = selSort.getOptions();
				 
				  int i = 0;
				 for (WebElement web : values) 
				 {
					  Sort_by = driver.findElement(By.id("products-orderby"));
					  selSort = new Select(Sort_by);
					  selSort.selectByIndex(i++);
					  Thread.sleep(2000);
				} 
				 
				 // wait for page reload
		            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("products-pagesize")));
				 
				 //display dropdown
				 WebElement display = driver.findElement(By.id("products-pagesize"));
				 Select selDisplay = new Select(display);
				 
				 List<WebElement> displayValues = selDisplay.getOptions();
				 
				 int j = 0;
				 for (WebElement web : displayValues) 
				 {
					 display = driver.findElement(By.id("products-pagesize"));
					 selDisplay = new Select(display);
					 selDisplay.selectByIndex(j++);
					  Thread.sleep(2000);
				}
				 
				 // wait for page reload
				 wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("products-viewmode")));
				 
				// ViewAs dropdown
				 WebElement view_as = driver.findElement(By.id("products-viewmode"));
				 Select selViews = new Select(view_as);

				 List<WebElement> viewValues = selViews.getOptions();

				 int k = 0;
				 for (WebElement web : viewValues)
				 {
				     view_as = driver.findElement(By.id("products-viewmode"));
				     selViews = new Select(view_as);
				     selViews.selectByIndex(k++);
				     Thread.sleep(2000);
				 }
				 
				 
				 logout();
				 
	}
}
