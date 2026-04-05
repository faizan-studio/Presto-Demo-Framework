package tests;

import org.testng.annotations.Test;

import POM.Country_list;
import POM.Entr_phone_num;
import POM.Location_popup;
import POM.Login_button;
import POM.Profile_logo;

public class SIgn_up_Test  extends BaseClass{
	@Test
	public void test1 ()
	{
		Location_popup lp = new Location_popup(dr);
		lp.Click_Profile_button();
		
	
		Profile_logo pl = new Profile_logo(dr);
		pl.Click_SignUp_popup();
		
		Login_button lb = new Login_button(dr);
		lb.Click_Log_in_but();
		
		Entr_phone_num epn = new Entr_phone_num(dr);
		epn.Click_Country_dropdown();
		
		Country_list cl = new Country_list(dr);
		cl.Click_Country_select("ind");
		cl.Click_Country();
		
		Entr_phone_num ep = new Entr_phone_num(dr);
		ep.Click_Enter_num("7208039930");
		ep.Confirm_but();
	}

}
