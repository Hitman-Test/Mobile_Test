package AppTesting;

	
	

	import java.net.MalformedURLException;
	import java.net.URL;

	import org.openqa.selenium.remote.DesiredCapabilities;
	import org.testng.annotations.Test;
	import io.appium.java_client.android.AndroidDriver;

	public class FirstStart {
		
		@Test 
			public void AppiumTest() throws MalformedURLException {
			
			
			//UiAutomator2Options options = new UiAutomator2Options();
//			  DesiredCapabilities capabilities = new DesiredCapabilities();
//		        capabilities.setCapability("deviceName", "Pixel");
//		        capabilities.setCapability("app", "C://Users//91876//eclipse-workspace//Appium//src//test//java//resources//apk.apk");
//		        
		        

		        DesiredCapabilities capabilities = new DesiredCapabilities();
		        capabilities.setCapability("platformName", "Android");                     // Platform name 
		        capabilities.setCapability("automationName", "UiAutomator2");              // UiAutomater --> Use for Andri
		        capabilities.setCapability("deviceName", "TesterPhone");
		        capabilities.setCapability("app", "//home//user/eclipse-workspace//MobileTesting//src//test//java//resources//ApiDemos-debug.apk");


			AndroidDriver driver = new AndroidDriver(new URL ("http://127.0.0.1:4723"), capabilities);
			
		//	driver.close();    // close the app 
			
		}

	}



