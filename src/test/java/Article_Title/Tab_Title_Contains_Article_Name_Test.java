package Article_Title;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Tab_Title_Contains_Article_Name_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		EdgeDriver dr = new EdgeDriver();
		
		LocaterManager lm = new LocaterManager();
		
		
		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));
		
		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("India");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();
		
		String article = dr.findElement(By.xpath(lm.getXpath("articletitle_Xpath"))).getText();
		
		System.out.println(article);
		String title = dr.getTitle();
		
		Thread.sleep(2000);
		if (title.contains("India - Wikipedia")) {
			System.out.println("Test Pass: Title is correct");
		} else {
			System.out.println("Test Fail: Title is not correct");
		}

		dr.quit();
	}

}
