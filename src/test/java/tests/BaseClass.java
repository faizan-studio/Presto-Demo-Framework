package tests;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import io.appium.java_client.android.AndroidDriver;

public class BaseClass {
	
	
	AndroidDriver dr;
	
	@BeforeTest
	public void  setup() throws MalformedURLException, InterruptedException {
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setCapability("appium:deviceName", "OPPO CPH2579");
		capabilities.setCapability("udid", "SSKBPJKRHYWO5LIF");
		capabilities.setCapability("platformName", "Android");
		capabilities.setCapability("appium:automationName", "UiAutomator2");
		capabilities.setCapability("appium:platformVersion", "15");
		
		// capabilities.setCapability("app_apk", "D:\\Eclipse\\AppiumPresto\\src\\test\\resources\\app_apk\\app-prod-release.apk");
		
		capabilities.setCapability("appium:appPackage", "com.chargepass.presto");
		capabilities.setCapability("appium:appActivity", "com.chargepass.presto.MainActivity");
		
		
		URL url = URI.create("http://127.0.0.1:4723/").toURL();
		 dr = new AndroidDriver(url, capabilities);
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
		Thread.sleep(5000);
		System.out.println("APplication started");
		
	}
	
	@AfterTest
	public void  teardown() {
		dr.close();
		dr.quit();
	}
	
	public void CaptureScreenShot( AndroidDriver  dr , String testname) throws IOException {

		TakesScreenshot Screenshot = ((TakesScreenshot)dr);

		File src = Screenshot.getScreenshotAs(OutputType.FILE);
		File dst = new File(System.getProperty("user.dir") +"//Screenshots//" + testname + ".png");
	
	}

}
