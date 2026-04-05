package POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class Location_popup {
	
	AndroidDriver dr;
	
	public Location_popup (AndroidDriver d)
	{
		dr = d;
		PageFactory.initElements(dr, this);
		
	}
	
	@AndroidFindBy (accessibility = "account button tappable") WebElement Profile;
	
	public  void Click_Profile_button()
	{
		Profile.click();
	}
	

}
