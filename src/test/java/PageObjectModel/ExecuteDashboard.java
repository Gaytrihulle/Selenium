    package PageObjectModel;

	import java.time.Duration;

	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.testng.annotations.Test;

	import com.crm.Pom.Dashboard;
	import com.crm.Pom.Login;

	public class ExecuteDashboard {

	    @Test
	    public void dashboardTest() throws InterruptedException {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	        driver.get("https://opensource-demo.orangehrmlive.com/");

	        // Login
	        Login log = new Login(driver);
	        log.username().sendKeys("Admin");
	        log.password().sendKeys("admin123");
	        log.loginButton().click();
             
	        Thread.sleep(3000);
	        // Dashboard
	        Dashboard dash = new Dashboard(driver);
	        Thread.sleep(3000);
	        System.out.println(dash.dashboardHeader().getText());

	        driver.close();
	    }
	

}
