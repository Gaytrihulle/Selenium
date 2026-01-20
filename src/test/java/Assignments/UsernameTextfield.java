package Assignments;

import static org.testng.Assert.assertEquals;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class UsernameTextfield {

	@Test
	public void checkUsernameTextField()
	{
		// 1. Open the browser
        WebDriver driver = new ChromeDriver();

        // 2. Maximize the browser
        driver.manage().window().maximize();
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

        // 3. Enter into OrangeHRM login page
        driver.get("https://opensource-demo.orangehrmlive.com/");
        
        String expected_username = "Admin";
         WebElement textField = driver.findElement(By.name("username"));
        textField.sendKeys(expected_username);
        
        String actual_username =  textField.getAttribute("value");
        
        assertEquals(actual_username, expected_username,"username is not entered");
        System.out.println("username is pass inside the textfield");
        
        driver.quit();
        
	}
}
