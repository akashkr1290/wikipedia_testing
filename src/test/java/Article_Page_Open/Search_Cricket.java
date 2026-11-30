package Article_Page_Open;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Search_Cricket {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		EdgeDriver dr = new EdgeDriver();
		LocaterManager lm = new LocaterManager();
		
		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));
		
		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("Cricket");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();
		
		Thread.sleep(2000);
		if(dr.findElement(By.xpath(lm.getXpath("articletitle_Xpath"))).isDisplayed()) {
			System.out.print("test is pass ");
			dr.quit();
		}else {
			System.out.println("test is not pass");
			dr.quit();
		}
	}

}
