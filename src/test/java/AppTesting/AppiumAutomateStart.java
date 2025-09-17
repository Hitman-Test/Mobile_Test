package AppTesting;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class AppiumAutomateStart {
	
	
	
	@Test
	public void AutomateStart() throws MalformedURLException, URISyntaxException {
		
//		
//		AppiumDriverLocalService service = new AppiumServiceBuilder()
//			    .withAppiumJS(new File("//usr//lib//node_modules//appium//build//lib//main.js"))
//			    .withIPAddress("127.0.0.1")
//			    .usingPort(4723)
//			    .build();
//			service.start();
//
//			System.out.println("Appium is started");

		
		DesiredCapabilities capabilities = new DesiredCapabilities();
		
		
		capabilities.setCapability("Platform", "Andriod");    
		capabilities.setCapability("automationName", "UiAutomator2");
		capabilities.setCapability("deviceName", "Tester28");
		capabilities.setCapability("app", "//home//user//eclipse-workspace//MobileTesting//src//test//java//resources//ApiDemos-debug.apk");
		
		// Actual Automation 
		// identify Element 
		
		
		AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(),capabilities);
		
		driver.quit();
		
	}

}
