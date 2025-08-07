package packagemaven.Project_maven;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage_fb 
{
	WebDriver driver;
	//step1
@FindBy(id="email")
WebElement username;

@FindBy(name="pass")
WebElement password;

@FindBy(xpath="//button[@id='u_0_5_AU']")
WebElement loginbtn;

//step2

public void UN()
{
	username.sendKeys("anuradhadabhole5020@gmail.com");

}
public void PWD()
{
	password.sendKeys("123456789");
}

public void login()
{
	loginbtn.click();
	
}
public Loginpage_fb(WebDriver driver)
{
	PageFactory.initElements(driver, this);
}

}
