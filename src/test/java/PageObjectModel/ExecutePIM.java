
	package PageObjectModel;

	import java.time.Duration;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	import com.crm.Pom.Dashboard;
	import com.crm.Pom.Login;
	import com.crm.Pom.PIM;

	public class ExecutePIM {

	    @Test
	    public void addEmployeeTest() throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

	        driver.get("https://opensource-demo.orangehrmlive.com/");

	        // Login
	        Login log = new Login(driver);
	        log.username().sendKeys("Admin");
	        log.password().sendKeys("admin123");
	        log.loginButton().click();

	        // Navigate to PIM
	        Dashboard dash = new Dashboard(driver);
	        dash.pimMenu().click();

	        // PIM Page
	        PIM pim = new PIM(driver);

	        System.out.println(pim.pimHeader().getText());

	        // Add Employee
	        pim.addEmployeeButton().click();

	        // Fill employee details
	        pim.firstName().sendKeys("Gaytri");
	        pim.middleName().sendKeys("QA");
	        pim.lastName().sendKeys("Automation");

	        Thread.sleep(3000);

	        // Save
	        pim.saveButton().click();

	        Thread.sleep(3000);
	        driver.close();
	    }
	

}
