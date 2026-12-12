package genaricWebDriverUtility;

 
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentTest;

public class UtilityClassObject {

	public static ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();

	public static ThreadLocal<ExtentTest> test= new ThreadLocal<ExtentTest>();
 
 	public static WebDriver getDriver() {
        return driver.get();
    }

	public static void setDriver(WebDriver sdriver) {
		driver.set(sdriver);
	}
	
	public static ExtentTest getTEST() {
        return  test.get(); 
    }

	public static void setTest(ExtentTest actTest) {
		test.set(actTest); 
	}

}
