package Article_Title;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class URL_Ends_With_Article_Name_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		EdgeDriver dr = new EdgeDriver(); 
		
		LocaterManager lm = new LocaterManager();
		
		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));
		
		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("India");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();
		
		dr.findElement(By.xpath(lm.getXpath("articletitle_Xpath")));
		
		Thread.sleep(2000);
		
		String url = dr.getCurrentUrl();
		System.out.println(url);
		
		if(url.contains("/wiki/India")) {
			System.out.println("Url Contails /wiki/India : Test Pass");
		} else {
			System.out.println("Test Failed");
		}
		
		dr.quit();
	}

}
