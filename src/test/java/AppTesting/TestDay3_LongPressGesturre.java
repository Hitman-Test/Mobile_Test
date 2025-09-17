package AppTesting;

import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class TestDay3_LongPressGesturre extends TestBaseClass{
	
	// Long Press --> Gesture 
	
	// If is't not working go through this documentation - https://github.com/AppiumTestDistribution/appium-gestures-plugin?tab=readme-ov-file	
	
	
	@Test
	public void LongPressGesture() {
		
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		System.out.println("Click on View");
		
		driver.findElement(AppiumBy.accessibilityId("Expandable Lists")).click();
        System.out.println("Click on the Expandable Lists");
		
        driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();
        System.out.println("Custom Adapter");
		
		
		
		
		
		
	}
	
	
	

	
	
	
	
}
