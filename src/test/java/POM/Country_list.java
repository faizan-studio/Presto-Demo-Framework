package POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class Country_list {
	

AndroidDriver dr;
	
	public Country_list (AndroidDriver d)
	{
		dr = d;
		PageFactory.initElements(dr, this);
		
	}
	
	@AndroidFindBy (xpath = "//android.widget.EditText") WebElement Country_select;
	
	public  void Click_Country_select(String Search_con)
	{
	
		Country_select.sendKeys(Search_con);
	}
	
	@AndroidFindBy (accessibility = "+91 India") WebElement Country_IND;
	
	public  void Click_Country()
	{
	
		Country_IND.click();
	}


}
