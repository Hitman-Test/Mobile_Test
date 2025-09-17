package AppTesting;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.appium.java_client.android.AndroidDriver;

public class TestBaseClass {
	
	public AndroidDriver driver;   // Golbaly Decalred 
	
	
	@BeforeClass
	public void setUp() throws MalformedURLException, URISyntaxException
	{
		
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
		
		
		
		System.out.println("App is Open");
		
		
		 driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(),capabilities);
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
		System.out.println("App is Closed");
		
		
	}

}
