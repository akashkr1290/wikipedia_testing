package Table_of_Contents;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Click_TOC_History_Section_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		EdgeDriver dr = new EdgeDriver();
		LocaterManager lm = new LocaterManager();
		
		dr.manage().window().maximize();
		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));
		
		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("India");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();
		
		Thread.sleep(2000);
		
		dr.findElement(By.xpath(lm.getXpath("tocHistory_Xpath"))).click();
		Thread.sleep(2000);
		
		String URL = dr.getCurrentUrl();
		System.out.println(URL);
		
		if (URL.contains("#History")) {
			System.out.println("Page scrolled to History section : Test Pass");
		} else {
			System.out.println("Test Failed");
		}

		dr.quit();
		
		
	}
}
