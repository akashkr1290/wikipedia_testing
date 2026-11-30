package Article_Page_Open;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Article_Talk_Tabs_Verification_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		EdgeDriver dr = new EdgeDriver();
		LocaterManager lm = new LocaterManager();
		
		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));
		
		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("India");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();
		
		Thread.sleep(2000);
		boolean article = dr.findElement(By.xpath(lm.getXpath("articleTabXpath"))).isDisplayed();
		boolean talk = dr.findElement(By.xpath(lm.getXpath("talkTabXpath"))).isDisplayed();
		
		if(article && talk) {
			System.out.println("article and talk tab displayed : test Pass");
		}else {
			System.out.println("test failed");
		}
		
		dr.quit();
	}

}
