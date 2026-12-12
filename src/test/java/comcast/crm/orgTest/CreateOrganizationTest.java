package comcast.crm.orgTest;

import java.io.IOException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.comcast.crm.objectrepositoryutility.CreatingNewOrganizationPage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfoPage;
import com.comcast.crm.objectrepositoryutility.OrganizationsPage;
import com.crm.eneric.baseutility.BBaseClass;

public class CreateOrganizationTest extends BBaseClass {

	@Test(groups = "SmokeTest")
	public void orgtest() throws Throwable {

		// Read the Test Data from the excel file
		String orgname = eutil.getDataFromExcelFile("test1", 5, 2) + jutil.getRandomNumber();

		Homepage hp = new Homepage(driver);
		hp.getOrgLink().click();

		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();

		CreatingNewOrganizationPage norg = new CreatingNewOrganizationPage(driver);
		norg.getOrgName().sendKeys(orgname);

		norg.getSavebtn().click();

		OrganizationInfoPage oi = new OrganizationInfoPage(driver);
		String header = oi.getHeader().getText();
		if (header.contains(orgname)) {
			System.out.println("pass");
		} else {
			System.out.println("fail");
		}

	}

	@Test(groups = "regretionTest")
	public void orgwithindustruytest() throws IOException {

		// Read the Test Data from the excel file
		String orgname = eutil.getDataFromExcelFile("test1", 5, 2) + jutil.getRandomNumber();
		String industrie = eutil.getDataFromExcelFile("test1", 5, 3);
		String p = eutil.getDataFromExcelFile("test1", 5, 4);

		Homepage hp = new Homepage(driver);
		hp.getOrgLink().click();

		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateNewOrgBtn().click();

		CreatingNewOrganizationPage norg = new CreatingNewOrganizationPage(driver);
		norg.getOrgName().sendKeys(orgname);

		WebElement drop = norg.getIndustryDeopdown();
		wutil.selectDD(drop, industrie);

		WebElement drop2 = norg.getTypedrop();
		wutil.selectDD(drop2, p);

		norg.getSavebtn().click();

		// verify expected result
		String headerinfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (headerinfo.contains(orgname)) {
			System.out.println(orgname + "is created  -PASS");
		} else {
			System.out.println(orgname + "is Not created  -FAIL");
		}

		// Verify the header org name is as expected
		String expextedOrgName = driver.findElement(By.id("dtlview_Organization Name")).getText();

		if (expextedOrgName.equals(orgname)) {
			System.out.println(orgname + "is created  -PASS");
		} else {
			System.out.println(orgname + "is Not created  -FAIL");
		}
	}

}
