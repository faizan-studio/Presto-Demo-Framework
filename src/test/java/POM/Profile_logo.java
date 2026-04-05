package POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class Profile_logo {
	
AndroidDriver dr;
	
	public Profile_logo (AndroidDriver d)
	{
		dr = d;
		PageFactory.initElements(dr, this);
		
	}
	
	@AndroidFindBy (accessibility = "Sign up now") WebElement SignUp_popup;
	
	public  void Click_SignUp_popup()
	{
		SignUp_popup.click();
	}
	

}
