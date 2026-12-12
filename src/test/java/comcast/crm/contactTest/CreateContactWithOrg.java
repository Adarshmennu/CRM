package comcast.crm.contactTest;

import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import com.comcast.crm.objectrepositoryutility.ContactPage;
import com.comcast.crm.objectrepositoryutility.ContactPopupPage;
import com.comcast.crm.objectrepositoryutility.CreatNewContactPage;
import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;
import com.crm.eneric.baseutility.BBaseClass;

@Listeners()
public class CreateContactWithOrg extends BBaseClass{

	@Test(groups = "regretionTest")
	public void createcontestwithorg() throws Throwable {
 
		// Read the Test Data from the excel file
		String lastName = eutil.getDataFromExcelFile("contact", 1, 2) + jutil.getRandomNumber();
		String orgname = eutil.getDataFromExcelFile("test1", 5,2)+jutil.getRandomNumber();
		String searchIn = eutil.getDataFromExcelFile("contact", 1,4);

		 

		 
		Homepage hp = new Homepage(driver);
		hp.getOrgLink().click();

		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();

		CreatingNewOrganizationPage norg = new CreatingNewOrganizationPage(driver);
		norg.getOrgName().sendKeys(orgname);
		 
		norg.getSavebtn().click(); 

		// verify expected result
		String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerinfo.contains(orgname)) {
			System.out.println(orgname + "is created  -PASS");
		} else {
			System.out.println(orgname + "is Not created  -FAIL");
		}

		 
		
		hp.getContactLink().click();
		
		ContactPage cp= new ContactPage(driver);
		cp.getCreateNewContactBtn().click();

		CreatNewContactPage ncp= new CreatNewContactPage(driver); 
		ncp.getLastName().sendKeys(lastName);
		
		ncp.getSelectOrg().click();
		 
		String currentwin = driver.getWindowHandle();
		Set<String> winIds = driver.getWindowHandles();
		 
		for (String win : winIds) {
 
			if (!win.equals(currentwin) ) {
				driver.switchTo().window(win);
				System.out.println("switc to pass");
				break;
				
			}
		} 
		
		ContactPopupPage conPopup=new ContactPopupPage(driver);
		conPopup.getSearchField().sendKeys(orgname);
		WebElement drop = conPopup.getSelectSearch();
		wutil.selectDD(drop, searchIn);
		conPopup.getSearchBtn().click();
		
		driver.findElement(By.xpath("//a[text()='"+orgname+"']"));
		
		driver.switchTo().window(currentwin);
		
		
		ncp.getSavebtn().click();  

		 
	}

}
