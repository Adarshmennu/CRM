package genaricWebDriverUtility;

 import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	//WebDriver driver=null; 
	public void launchBrowser(WebDriver driver,String browser) {
		
		if (browser.contains("chrome")) {
			driver=new ChromeDriver(); 
		}else if (browser.contains("edeg")) {
			driver=new EdgeDriver();
		}else if (browser.contains("safari")) {
			driver=new SafariDriver();
		}else {
			driver=new ChromeDriver();
		}
		
	}
	
	public void implicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	public void explicitWait(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	public void maximizeTheBrowser(WebDriver driver) {
		driver.manage().window().maximize();
	}
	
	
	public void selectDD(WebElement element, String text ) {
		Select s=new Select(element);
		s.selectByVisibleText(text);
	} 
	
	public void selectDD(WebElement element, int index ) {
		Select s=new Select(element);
		s.selectByIndex(index);
	} 
	
	 
//	public void switchToWindow() {
//		String currentWindow = driver.getWindowHandle();
//		Set<String> windows = driver.getWindowHandles();
//		for (String window : windows) {
//			
//			if (!window.equals(currentWindow)) {
//				driver.switchTo().window(window);
//				break;
//			}
//		}
//		
//	}
	
	public void switchToTabOnURL(WebDriver driver,String partialUrl) {
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> iterate=windows.iterator();
		
		while (iterate.hasNext()) {
			String windowId = iterate.next();
			driver.switchTo().window(windowId);
			
			String actURL = driver.getCurrentUrl();
			if (actURL.contains( partialUrl)) {
				break;
			}
		}
	}
	
	
	public void switchToTabOnTitle(WebDriver driver,String title) {
		Set<String> windows = driver.getWindowHandles();
		Iterator<String> iterate=windows.iterator();
		
		while (iterate.hasNext()) {
			String windowId = iterate.next();
			driver.switchTo().window(windowId);
			
			String actTitle = driver.getTitle();
			if (actTitle.contains(title)) {
				break;
			}
		}
	}
	
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
	}
	
	public void switchToFrame(WebDriver driver,String name) {
		driver.switchTo().frame(name);
	}
	
	public void switchToFrame(WebDriver driver,WebElement element) {
		driver.switchTo().frame(element);
	}
	
	
	public void switchToAlartANdAceept(WebDriver driver) {
		driver.switchTo().alert().accept();
	} 
	
	public void switchToAlartAndCencle(WebDriver driver) {
		driver.switchTo().alert().dismiss(); 
	}
	
	
	public void mouseMoveOnElement(WebDriver driver,WebElement element) {
		Actions action=new Actions(driver);
		action.moveToElement(element).perform();
		
	}
	
	public void d(WebDriver driver,WebElement element) {
		Actions action=new Actions(driver);
		action.doubleClick(element).perform();
		
	}
}
