package AppTesting;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class TestScrollView {
	
	
	
	@Test
	public void ScrollView() throws MalformedURLException, URISyntaxException {
		
		DesiredCapabilities capabilities = new DesiredCapabilities();
		capabilities.setCapability("app", "//home//user//eclipse-workspace//MobileTesting//src//test//java//resources//ApiDemos-debug.apk");
		capabilities.setCapability("deviceName", "Tester28");
		capabilities.setCapability("Platform", "Andriod");
		capabilities.setCapability("automationName", "UiAutomator2");
		
	
		AndroidDriver driver = new AndroidDriver(new URI("http://192.168.31.53:4723").toURL(), capabilities);
		
		System.out.println("App is open");
		
		driver.findElement(AppiumBy.accessibilityId("Views"));
		System.out.println("Click on the View");
		
//		driver.findElement(AppiumBy.androidDataMatcher("Expandable Lists"));
//		System.out.println(" Click on Expandable Lists");
		
		
		// automationUIAutomateriD ----> Locater
		
		// Scroll View
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"));"));
		System.out.println("Scroll Down the Page");
		
	}
	

}
