package Article_Title;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Search_Taj_Mahal_And_Verify_Title_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		EdgeDriver dr = new EdgeDriver();
		LocaterManager lm = new LocaterManager();
		
		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));
		
		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("Taj Mahal");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();
		
		Thread.sleep(2000);
		String H1Text = dr.findElement(By.xpath(lm.getXpath("articletitle_Xpath"))).getText();
		System.out.println(H1Text);
		
		if(H1Text.equals("Taj Mahal")) {
			System.out.println("H1 is 'Taj Mahal ' : Test pass");
		} else {
			System.out.println("Test Failed");
		}
		
		dr.quit();
		
		
	}

}
