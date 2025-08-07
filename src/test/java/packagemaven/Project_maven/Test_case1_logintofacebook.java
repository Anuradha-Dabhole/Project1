package packagemaven.Project_maven;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test_case1_logintofacebook 
{
	@Test
	public void logintofacebook()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		Loginpage_fb login = new Loginpage_fb(driver);
		login.UN();
		login.PWD();
		login.login();
		
		
		
	}

}
