package genaricListenerUtility;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.crm.eneric.baseutility.BBaseClass;

public class ListenerImplementation implements ITestListener, ISuiteListener {
	@Override
	public void onStart(ITestContext context) {
		System.out.println("Report Configuration");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("Report backup");
	}

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("=====" + result.getMethod().getMethodName() + "====");
	}

	@Override
	public void onTestSuccess(ITestResult result) {

		System.out.println("=====" + result.getMethod().getMethodName() + "==End==");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			String tsName = result.getMethod().getMethodName();
			TakesScreenshot ts = (TakesScreenshot)   BBaseClass.sdriver;// [driver]
			// [Driver is present baseClass we can't invoke the methods in baseclass because
			// those are config methods
			// and we can't make driver as static because it will not support in parallel
			// execution]
			File src = ts.getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(src, new File("./Screenshot/" + tsName + ".png"));
		} catch (IOException e) {

			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
	}

}