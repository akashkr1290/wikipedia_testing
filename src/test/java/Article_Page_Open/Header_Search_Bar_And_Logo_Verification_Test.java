package Article_Page_Open;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Header_Search_Bar_And_Logo_Verification_Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		EdgeDriver dr = new EdgeDriver();
		dr.manage().window().maximize();
		LocaterManager lm = new LocaterManager();
		
		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));
		
		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("India");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();
		
		boolean logo = dr.findElement(By.xpath(lm.getXpath("logoXpath"))).isDisplayed();
		boolean headerSearch = dr.findElement(By.xpath(lm.getXpath("headerSearchXpath"))).isDisplayed();
		
		if(logo && headerSearch) {
			System.out.println("logo and header Search Displayed : Test is Passed");
		}else {
			System.out.println("Test is failed.");
		}
		
		dr.quit();
		
	}

}
