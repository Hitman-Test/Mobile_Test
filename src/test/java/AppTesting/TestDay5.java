package AppTesting;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;

public class TestDay5 {
	
	
	@Test()
	public void DragAndDroP() throws MalformedURLException, URISyntaxException
	{
		
		DesiredCapabilities capabilities = new DesiredCapabilities();
		
		
		capabilities.setCapability("app", "//home//user//eclipse-workspace//MobileTesting//src//test//java//resources//ApiDemos-debug.apk");
		capabilities.setCapability("Platform", "Android");
		capabilities.setCapability("automationName", "UiAutomator2");
		capabilities.setCapability("deviceName", "Tester28");
		
		AndroidDriver driver = new AndroidDriver(new URI("http://127.0.0.1:4723/").toURL(), capabilities);
		System.out.println("App is OPen");
		
		
		
	}
	

}
