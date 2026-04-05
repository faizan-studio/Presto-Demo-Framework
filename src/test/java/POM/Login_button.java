package POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class Login_button {
	
AndroidDriver dr;
	
	public Login_button (AndroidDriver d)
	{
		dr = d;
		PageFactory.initElements(dr, this);
		
	}
	
	@AndroidFindBy (accessibility = "Log in") WebElement Log_in_but;
	
	public  void Click_Log_in_but()
	{
		Log_in_but.click();
	}

}
