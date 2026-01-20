package com.crm.Pom;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
public class PIM {

	 @FindBy(xpath = "//h6[text()='PIM']")
	    private WebElement pimHeader;

	    @FindBy(xpath = "//button[normalize-space()='Add']")
	    private WebElement addEmployeeButton;

	    @FindBy(name = "firstName")
	    private WebElement firstName;

	    @FindBy(name = "middleName")
	    private WebElement middleName;

	    @FindBy(name = "lastName")
	    private WebElement lastName;

	    @FindBy(xpath = "//button[@type='submit']")
	    private WebElement saveButton;

	    // Constructor
	    public PIM(WebDriver driver) {
	        PageFactory.initElements(driver, this);
	    }

	    // Getters
	    public WebElement pimHeader() 
	    {
	    	return pimHeader; 
	    }
	    
	    public WebElement addEmployeeButton() 
	    {
	    	return addEmployeeButton; 
	    }
	    
	    public WebElement firstName() 
	    {
	    	return firstName;
	    	
	    }
	    
	    public WebElement middleName() 
	    {
	    	return middleName; 
	    }
	    
	    public WebElement lastName() 
	    { 
	    	return lastName;
	    }
	    
	    public WebElement saveButton() 
	    { 
	    	return saveButton; 
	    }
}
