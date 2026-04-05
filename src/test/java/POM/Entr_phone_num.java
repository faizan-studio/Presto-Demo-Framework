package POM;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;

public class Entr_phone_num {

AndroidDriver dr;
	
	public Entr_phone_num (AndroidDriver d)
	{
		dr = d;
		PageFactory.initElements(dr, this);
		
	}
	
	@AndroidFindBy (accessibility = "+1") WebElement Country_dropdown;
	
	public  void Click_Country_dropdown()
	{
		Country_dropdown.click();
	}
	
	@AndroidFindBy (xpath ="//android.widget.EditText") WebElement Enter_num;
	
	public  void Click_Enter_num(String Number)
	{
		Enter_num.sendKeys(Number);
		
		}
	
	@AndroidFindBy (accessibility = "Confirm") WebElement Confirm_but;
	
	public  void Confirm_but()
	{
		Enter_num.click();
		
		}


	
}
