package comcast.crm.contactTest;


import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.CreatNewContactPage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.crm.eneric.baseutility.BBaseClass;

public class CreateCountactWithSupportDateTest extends BBaseClass{

	@Test(groups = "regretionTest")
	public void createContestwithSupportDate() throws Throwable {

		String lastName = eutil.getDataFromExcelFile("contact", 1, 2) + jutil.getRandomNumber();
		
		Homepage hp=new Homepage(driver);
		hp.getContactLink().click();
		
		ContactPage cp= new ContactPage(driver);
		cp.getCreateNewContactBtn().click();

		CreatNewContactPage ncp= new CreatNewContactPage(driver); 
		ncp.getLastName().sendKeys(lastName);
		
		String startDate = jutil.getSystemDate();
		String endDate=jutil.getRequiredDateYYYYDDMM(30);
		
		ncp.getStartDate().clear();
		ncp.getStartDate().sendKeys(startDate);;
		ncp.getEndDate().clear();
		ncp.getEndDate().sendKeys(endDate);
 
		 ncp.getSavebtn().click(); 
		
		
		 

		// verify expected result
		String headerinfo = cp.getAutualHeader().getText();
		if (headerinfo.contains(lastName)) {
			System.out.println(lastName + "is created  -PASS");
		} else {
			System.out.println(lastName + "is Not created  -FAIL");
		}

		// Verify the header org name is as expected
		String expextedOrgName = driver.findElement(By.className("dvHeaderText")).getText();

		if (expextedOrgName.equals(lastName)) {
			System.out.println(lastName + "is created  -PASS");
		} else {
			System.out.println(lastName + "is Not created  -FAIL");
		}
		 

	}
}
